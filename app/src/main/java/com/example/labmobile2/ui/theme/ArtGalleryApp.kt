package com.example.labmobile2.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxHeight
import com.example.labmobile2.R
import com.example.labmobile2.data.artworks
import com.example.labmobile2.model.Artwork

@Composable
fun ArtGalleryApp() {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE

    // Сохраняем текущий индекс при повороте экрана
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }

    if (isLandscape) {
        LandscapeLayout(
            currentIndex = currentIndex,
            onPreviousClick = { if (currentIndex > 0) currentIndex-- },
            onNextClick = { if (currentIndex < artworks.size - 1) currentIndex++ }
        )
    } else {
        PortraitLayout(
            currentIndex = currentIndex,
            onPreviousClick = { if (currentIndex > 0) currentIndex-- },
            onNextClick = { if (currentIndex < artworks.size - 1) currentIndex++ }
        )
    }
}

@Composable
fun PortraitLayout(
    currentIndex: Int,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit
) {
    val artwork = artworks[currentIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        // Изображение
        ArtworkImage(
            artwork = artwork,
            modifier = Modifier
                .weight(3f)
                .fillMaxWidth()
                .padding(8.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Описание
        ArtworkDescription(
            artwork = artwork,
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Кнопки навигации
        NavigationButtons(
            currentIndex = currentIndex,
            onPreviousClick = onPreviousClick,
            onNextClick = onNextClick,
            modifier = Modifier
                .weight(0.8f)
                .fillMaxWidth()
        )
    }
}

@Composable
fun LandscapeLayout(
    currentIndex: Int,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit
) {
    val artwork = artworks[currentIndex]

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Изображение
        ArtworkImage(
            artwork = artwork,
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(8.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Описание
            ArtworkDescription(
                artwork = artwork,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Кнопки навигации
            NavigationButtons(
                currentIndex = currentIndex,
                onPreviousClick = onPreviousClick,
                onNextClick = onNextClick,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun ArtworkImage(artwork: Artwork, modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = artwork.imageResId),
        contentDescription = artwork.contentDescription,
        modifier = modifier
    )
}

@Composable
fun ArtworkDescription(artwork: Artwork, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(id = artwork.titleResId),
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = stringResource(id = artwork.authorResId),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
            fontSize = 18.sp
        )
    }
}

@Composable
fun NavigationButtons(
    currentIndex: Int,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isFirst = currentIndex == 0
    val isLast = currentIndex == artworks.size - 1

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Кнопка "Предыдущий"
        Button(
            onClick = onPreviousClick,
            enabled = !isFirst,
            modifier = Modifier
                .weight(1f)
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                disabledContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
            )
        ) {
            Text(
                text = stringResource(id = R.string.button_previous),
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Кнопка "Следующий"
        Button(
            onClick = onNextClick,
            enabled = !isLast,
            modifier = Modifier
                .weight(1f)
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                disabledContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
            )
        ) {
            Text(
                text = stringResource(id = R.string.button_next),
                fontSize = 16.sp
            )
        }
    }
}
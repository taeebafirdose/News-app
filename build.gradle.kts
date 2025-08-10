
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.newsapplication"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.newsapplication"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {
    implementation(libs.appcompat.v130)
    implementation(libs.material.v130)
    implementation(libs.constraintlayout.v204)
    implementation(libs.activity)
    testImplementation(libs.junit)
    androidTestImplementation(libs.junit.v112)
    androidTestImplementation(libs.espresso.core.v330)

    implementation (libs.glide);
    implementation (libs.retrofit);
    implementation (libs.converter.gson);

}
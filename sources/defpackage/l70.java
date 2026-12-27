package defpackage;

import android.hardware.biometrics.BiometricPrompt;
public abstract class l70 {
    public static int a(BiometricPrompt.AuthenticationResult authenticationResult) {
        return authenticationResult.getAuthenticationType();
    }
}

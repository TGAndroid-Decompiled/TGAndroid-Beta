package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class l65 extends BiometricPrompt$AuthenticationCallback {
    public final n65 a;

    public l65(n65 n65Var) {
        this.a = n65Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        n65 n65Var = this.a;
        if (n65Var.f() && !n65Var.f) {
            if (i != 10 && i != 5) {
                n65Var.a();
            } else {
                n65Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class m65 extends BiometricPrompt$AuthenticationCallback {
    public final o65 a;

    public m65(o65 o65Var) {
        this.a = o65Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        o65 o65Var = this.a;
        if (o65Var.f() && !o65Var.f) {
            if (i != 10 && i != 5) {
                o65Var.a();
            } else {
                o65Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

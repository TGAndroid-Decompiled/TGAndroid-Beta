package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class h75 extends BiometricPrompt$AuthenticationCallback {
    public final j75 a;

    public h75(j75 j75Var) {
        this.a = j75Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        j75 j75Var = this.a;
        if (j75Var.f() && !j75Var.f) {
            if (i != 10 && i != 5) {
                j75Var.a();
            } else {
                j75Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

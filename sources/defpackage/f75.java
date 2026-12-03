package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class f75 extends BiometricPrompt$AuthenticationCallback {
    public final h75 a;

    public f75(h75 h75Var) {
        this.a = h75Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        h75 h75Var = this.a;
        if (h75Var.f() && !h75Var.f) {
            if (i != 10 && i != 5) {
                h75Var.a();
            } else {
                h75Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

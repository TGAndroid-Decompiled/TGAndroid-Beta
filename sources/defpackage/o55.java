package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class o55 extends BiometricPrompt$AuthenticationCallback {
    public final q55 a;

    public o55(q55 q55Var) {
        this.a = q55Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        q55 q55Var = this.a;
        if (q55Var.f() && !q55Var.f) {
            if (i != 10 && i != 5) {
                q55Var.a();
            } else {
                q55Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

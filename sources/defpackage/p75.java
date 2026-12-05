package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class p75 extends BiometricPrompt$AuthenticationCallback {
    public final r75 a;

    public p75(r75 r75Var) {
        this.a = r75Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        r75 r75Var = this.a;
        if (r75Var.f() && !r75Var.f) {
            if (i != 10 && i != 5) {
                r75Var.a();
            } else {
                r75Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

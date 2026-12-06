package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class v75 extends BiometricPrompt$AuthenticationCallback {
    public final x75 a;

    public v75(x75 x75Var) {
        this.a = x75Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        x75 x75Var = this.a;
        if (x75Var.f() && !x75Var.f) {
            if (i != 10 && i != 5) {
                x75Var.a();
            } else {
                x75Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

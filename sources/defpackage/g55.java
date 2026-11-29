package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class g55 extends BiometricPrompt$AuthenticationCallback {
    public final i55 a;

    public g55(i55 i55Var) {
        this.a = i55Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        i55 i55Var = this.a;
        if (i55Var.f() && !i55Var.f) {
            if (i != 10 && i != 5) {
                i55Var.a();
            } else {
                i55Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

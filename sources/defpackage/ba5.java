package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class ba5 extends BiometricPrompt$AuthenticationCallback {
    public final da5 a;

    public ba5(da5 da5Var) {
        this.a = da5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        da5 da5Var = this.a;
        if (da5Var.f() && !da5Var.f) {
            if (i != 10 && i != 5) {
                da5Var.a();
            } else {
                da5Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

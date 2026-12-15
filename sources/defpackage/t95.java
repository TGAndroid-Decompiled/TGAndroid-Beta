package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class t95 extends BiometricPrompt$AuthenticationCallback {
    public final v95 a;

    public t95(v95 v95Var) {
        this.a = v95Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        v95 v95Var = this.a;
        if (v95Var.f() && !v95Var.f) {
            if (i != 10 && i != 5) {
                v95Var.a();
            } else {
                v95Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class sf5 extends BiometricPrompt$AuthenticationCallback {
    public final uf5 a;

    public sf5(uf5 uf5Var) {
        this.a = uf5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        uf5 uf5Var = this.a;
        if (uf5Var.f() && !uf5Var.f) {
            if (i != 10 && i != 5) {
                uf5Var.a();
            } else {
                uf5Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class gb5 extends BiometricPrompt$AuthenticationCallback {
    public final ib5 a;

    public gb5(ib5 ib5Var) {
        this.a = ib5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ib5 ib5Var = this.a;
        if (ib5Var.f() && !ib5Var.f) {
            if (i != 10 && i != 5) {
                ib5Var.a();
            } else {
                ib5Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

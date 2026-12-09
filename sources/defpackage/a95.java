package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class a95 extends BiometricPrompt$AuthenticationCallback {
    public final c95 a;

    public a95(c95 c95Var) {
        this.a = c95Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        c95 c95Var = this.a;
        if (c95Var.f() && !c95Var.f) {
            if (i != 10 && i != 5) {
                c95Var.a();
            } else {
                c95Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

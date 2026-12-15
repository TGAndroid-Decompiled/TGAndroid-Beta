package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class v95 extends BiometricPrompt$AuthenticationCallback {
    public final x95 a;

    public v95(x95 x95Var) {
        this.a = x95Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        x95 x95Var = this.a;
        if (x95Var.f() && !x95Var.f) {
            if (i != 10 && i != 5) {
                x95Var.a();
            } else {
                x95Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

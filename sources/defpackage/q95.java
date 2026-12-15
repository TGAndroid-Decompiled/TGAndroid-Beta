package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class q95 extends BiometricPrompt$AuthenticationCallback {
    public final s95 a;

    public q95(s95 s95Var) {
        this.a = s95Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        s95 s95Var = this.a;
        if (s95Var.f() && !s95Var.f) {
            if (i != 10 && i != 5) {
                s95Var.a();
            } else {
                s95Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

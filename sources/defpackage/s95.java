package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class s95 extends BiometricPrompt$AuthenticationCallback {
    public final u95 a;

    public s95(u95 u95Var) {
        this.a = u95Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        u95 u95Var = this.a;
        if (u95Var.f() && !u95Var.f) {
            if (i != 10 && i != 5) {
                u95Var.a();
            } else {
                u95Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

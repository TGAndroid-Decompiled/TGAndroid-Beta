package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class of5 extends BiometricPrompt$AuthenticationCallback {
    public final qf5 a;

    public of5(qf5 qf5Var) {
        this.a = qf5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        qf5 qf5Var = this.a;
        if (qf5Var.f() && !qf5Var.f) {
            if (i != 10 && i != 5) {
                qf5Var.a();
            } else {
                qf5Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

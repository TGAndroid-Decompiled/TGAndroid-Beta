package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class ib5 extends BiometricPrompt$AuthenticationCallback {
    public final kb5 a;

    public ib5(kb5 kb5Var) {
        this.a = kb5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        kb5 kb5Var = this.a;
        if (kb5Var.f() && !kb5Var.f) {
            if (i != 10 && i != 5) {
                kb5Var.a();
            } else {
                kb5Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

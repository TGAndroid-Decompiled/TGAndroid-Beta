package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class je5 extends BiometricPrompt$AuthenticationCallback {
    public final le5 a;

    public je5(le5 le5Var) {
        this.a = le5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        le5 le5Var = this.a;
        if (le5Var.f() && !le5Var.f) {
            if (i != 10 && i != 5) {
                le5Var.a();
            } else {
                le5Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

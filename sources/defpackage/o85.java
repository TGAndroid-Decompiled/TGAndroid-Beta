package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class o85 extends BiometricPrompt$AuthenticationCallback {
    public final q85 a;

    public o85(q85 q85Var) {
        this.a = q85Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        q85 q85Var = this.a;
        if (q85Var.f() && !q85Var.f) {
            if (i != 10 && i != 5) {
                q85Var.a();
            } else {
                q85Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

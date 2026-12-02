package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class g75 extends BiometricPrompt$AuthenticationCallback {
    public final i75 a;

    public g75(i75 i75Var) {
        this.a = i75Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        i75 i75Var = this.a;
        if (i75Var.f() && !i75Var.f) {
            if (i != 10 && i != 5) {
                i75Var.a();
            } else {
                i75Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

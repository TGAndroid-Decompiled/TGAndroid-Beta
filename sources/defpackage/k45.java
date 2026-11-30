package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class k45 extends BiometricPrompt$AuthenticationCallback {
    public final m45 a;

    public k45(m45 m45Var) {
        this.a = m45Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        m45 m45Var = this.a;
        if (m45Var.f() && !m45Var.f) {
            if (i != 10 && i != 5) {
                m45Var.a();
            } else {
                m45Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

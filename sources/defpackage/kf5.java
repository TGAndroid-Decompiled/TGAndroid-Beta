package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class kf5 extends BiometricPrompt$AuthenticationCallback {
    public final mf5 a;

    public kf5(mf5 mf5Var) {
        this.a = mf5Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        mf5 mf5Var = this.a;
        if (mf5Var.f() && !mf5Var.f) {
            if (i != 10 && i != 5) {
                mf5Var.a();
            } else {
                mf5Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}

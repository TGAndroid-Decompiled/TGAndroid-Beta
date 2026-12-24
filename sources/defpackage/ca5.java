package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class ca5 extends FingerprintManager.AuthenticationCallback {
    public final da5 a;

    public ca5(da5 da5Var) {
        this.a = da5Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            da5 da5Var = this.a;
            if (!da5Var.f) {
                if (i == 5) {
                    da5Var.c("AUTH_CANCELED");
                } else {
                    da5Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(wi6.M0(2131742587, null));
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        da5 da5Var = this.a;
        if (!da5Var.f) {
            da5Var.c(null);
        }
    }
}

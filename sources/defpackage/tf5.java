package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class tf5 extends FingerprintManager.AuthenticationCallback {
    public final uf5 a;

    public tf5(uf5 uf5Var) {
        this.a = uf5Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            uf5 uf5Var = this.a;
            if (!uf5Var.f) {
                if (i == 5) {
                    uf5Var.c("AUTH_CANCELED");
                } else {
                    uf5Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(xo6.M0(2131742556, null));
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
        uf5 uf5Var = this.a;
        if (!uf5Var.f) {
            uf5Var.c(null);
        }
    }
}

package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class hb5 extends FingerprintManager.AuthenticationCallback {
    public final ib5 a;

    public hb5(ib5 ib5Var) {
        this.a = ib5Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            ib5 ib5Var = this.a;
            if (!ib5Var.f) {
                if (i == 5) {
                    ib5Var.c("AUTH_CANCELED");
                } else {
                    ib5Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(ki6.M0(2131742559, null));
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
        ib5 ib5Var = this.a;
        if (!ib5Var.f) {
            ib5Var.c(null);
        }
    }
}

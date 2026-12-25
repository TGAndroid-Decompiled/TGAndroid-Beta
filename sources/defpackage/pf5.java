package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class pf5 extends FingerprintManager.AuthenticationCallback {
    public final qf5 a;

    public pf5(qf5 qf5Var) {
        this.a = qf5Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            qf5 qf5Var = this.a;
            if (!qf5Var.f) {
                if (i == 5) {
                    qf5Var.c("AUTH_CANCELED");
                } else {
                    qf5Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(uo6.M0(2131742559, null));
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
        qf5 qf5Var = this.a;
        if (!qf5Var.f) {
            qf5Var.c(null);
        }
    }
}

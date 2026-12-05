package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class q75 extends FingerprintManager.AuthenticationCallback {
    public final r75 a;

    public q75(r75 r75Var) {
        this.a = r75Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            r75 r75Var = this.a;
            if (!r75Var.f) {
                if (i == 5) {
                    r75Var.c("AUTH_CANCELED");
                } else {
                    r75Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(ag6.M0(2131742708, null));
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
        r75 r75Var = this.a;
        if (!r75Var.f) {
            r75Var.c(null);
        }
    }
}

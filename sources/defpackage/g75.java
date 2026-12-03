package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class g75 extends FingerprintManager.AuthenticationCallback {
    public final h75 a;

    public g75(h75 h75Var) {
        this.a = h75Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            h75 h75Var = this.a;
            if (!h75Var.f) {
                if (i == 5) {
                    h75Var.c("AUTH_CANCELED");
                } else {
                    h75Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(of6.M0(2131742753, null));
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
        h75 h75Var = this.a;
        if (!h75Var.f) {
            h75Var.c(null);
        }
    }
}

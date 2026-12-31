package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class p85 extends FingerprintManager.AuthenticationCallback {
    public final q85 a;

    public p85(q85 q85Var) {
        this.a = q85Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            q85 q85Var = this.a;
            if (!q85Var.f) {
                if (i == 5) {
                    q85Var.c("AUTH_CANCELED");
                } else {
                    q85Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(rf6.M0(2131742522, null));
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
        q85 q85Var = this.a;
        if (!q85Var.f) {
            q85Var.c(null);
        }
    }
}

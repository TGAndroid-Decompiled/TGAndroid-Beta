package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class p55 extends FingerprintManager.AuthenticationCallback {
    public final q55 a;

    public p55(q55 q55Var) {
        this.a = q55Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            q55 q55Var = this.a;
            if (!q55Var.f) {
                if (i == 5) {
                    q55Var.c("AUTH_CANCELED");
                } else {
                    q55Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(xd6.M0(2131742759, null));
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
        q55 q55Var = this.a;
        if (!q55Var.f) {
            q55Var.c(null);
        }
    }
}

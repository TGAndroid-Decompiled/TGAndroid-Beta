package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class b95 extends FingerprintManager.AuthenticationCallback {
    public final c95 a;

    public b95(c95 c95Var) {
        this.a = c95Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            c95 c95Var = this.a;
            if (!c95Var.f) {
                if (i == 5) {
                    c95Var.c("AUTH_CANCELED");
                } else {
                    c95Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(kh6.M0(2131742700, null));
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
        c95 c95Var = this.a;
        if (!c95Var.f) {
            c95Var.c(null);
        }
    }
}

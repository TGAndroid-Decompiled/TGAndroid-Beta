package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class a95 extends FingerprintManager.AuthenticationCallback {
    public final b95 a;

    public a95(b95 b95Var) {
        this.a = b95Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            b95 b95Var = this.a;
            if (!b95Var.f) {
                if (i == 5) {
                    b95Var.c("AUTH_CANCELED");
                } else {
                    b95Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(jh6.M0(2131742686, null));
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
        b95 b95Var = this.a;
        if (!b95Var.f) {
            b95Var.c(null);
        }
    }
}

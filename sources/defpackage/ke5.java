package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class ke5 extends FingerprintManager.AuthenticationCallback {
    public final le5 a;

    public ke5(le5 le5Var) {
        this.a = le5Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            le5 le5Var = this.a;
            if (!le5Var.f) {
                if (i == 5) {
                    le5Var.c("AUTH_CANCELED");
                } else {
                    le5Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(on6.M0(2131742632, null));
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
        le5 le5Var = this.a;
        if (!le5Var.f) {
            le5Var.c(null);
        }
    }
}

package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class lf5 extends FingerprintManager.AuthenticationCallback {
    public final mf5 a;

    public lf5(mf5 mf5Var) {
        this.a = mf5Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            mf5 mf5Var = this.a;
            if (!mf5Var.f) {
                if (i == 5) {
                    mf5Var.c("AUTH_CANCELED");
                } else {
                    mf5Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(qo6.M0(2131742559, null));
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
        mf5 mf5Var = this.a;
        if (!mf5Var.f) {
            mf5Var.c(null);
        }
    }
}

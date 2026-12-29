package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class jb5 extends FingerprintManager.AuthenticationCallback {
    public final kb5 a;

    public jb5(kb5 kb5Var) {
        this.a = kb5Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            kb5 kb5Var = this.a;
            if (!kb5Var.f) {
                if (i == 5) {
                    kb5Var.c("AUTH_CANCELED");
                } else {
                    kb5Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(fj6.M0(2131742524, null));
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
        kb5 kb5Var = this.a;
        if (!kb5Var.f) {
            kb5Var.c(null);
        }
    }
}

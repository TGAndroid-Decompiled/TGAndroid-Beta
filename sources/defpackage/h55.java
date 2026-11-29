package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class h55 extends FingerprintManager.AuthenticationCallback {
    public final i55 a;

    public h55(i55 i55Var) {
        this.a = i55Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            i55 i55Var = this.a;
            if (!i55Var.f) {
                if (i == 5) {
                    i55Var.c("AUTH_CANCELED");
                } else {
                    i55Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(nd6.M0(2131742735, null));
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
        i55 i55Var = this.a;
        if (!i55Var.f) {
            i55Var.c(null);
        }
    }
}

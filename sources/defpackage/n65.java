package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class n65 extends FingerprintManager.AuthenticationCallback {
    public final o65 a;

    public n65(o65 o65Var) {
        this.a = o65Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            o65 o65Var = this.a;
            if (!o65Var.f) {
                if (i == 5) {
                    o65Var.c("AUTH_CANCELED");
                } else {
                    o65Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(ve6.M0(2131742759, null));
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
        o65 o65Var = this.a;
        if (!o65Var.f) {
            o65Var.c(null);
        }
    }
}

package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class m65 extends FingerprintManager.AuthenticationCallback {
    public final n65 a;

    public m65(n65 n65Var) {
        this.a = n65Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            n65 n65Var = this.a;
            if (!n65Var.f) {
                if (i == 5) {
                    n65Var.c("AUTH_CANCELED");
                } else {
                    n65Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(ue6.M0(2131742754, null));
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
        n65 n65Var = this.a;
        if (!n65Var.f) {
            n65Var.c(null);
        }
    }
}

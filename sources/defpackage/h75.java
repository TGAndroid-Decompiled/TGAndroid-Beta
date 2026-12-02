package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class h75 extends FingerprintManager.AuthenticationCallback {
    public final i75 a;

    public h75(i75 i75Var) {
        this.a = i75Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            i75 i75Var = this.a;
            if (!i75Var.f) {
                if (i == 5) {
                    i75Var.c("AUTH_CANCELED");
                } else {
                    i75Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(pf6.M0(2131742753, null));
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
        i75 i75Var = this.a;
        if (!i75Var.f) {
            i75Var.c(null);
        }
    }
}

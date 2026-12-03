package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class i75 extends FingerprintManager.AuthenticationCallback {
    public final j75 a;

    public i75(j75 j75Var) {
        this.a = j75Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            j75 j75Var = this.a;
            if (!j75Var.f) {
                if (i == 5) {
                    j75Var.c("AUTH_CANCELED");
                } else {
                    j75Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(qf6.M0(2131742750, null));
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
        j75 j75Var = this.a;
        if (!j75Var.f) {
            j75Var.c(null);
        }
    }
}

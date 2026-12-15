package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class u95 extends FingerprintManager.AuthenticationCallback {
    public final v95 a;

    public u95(v95 v95Var) {
        this.a = v95Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            v95 v95Var = this.a;
            if (!v95Var.f) {
                if (i == 5) {
                    v95Var.c("AUTH_CANCELED");
                } else {
                    v95Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(ii6.M0(2131742669, null));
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
        v95 v95Var = this.a;
        if (!v95Var.f) {
            v95Var.c(null);
        }
    }
}

package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class r95 extends FingerprintManager.AuthenticationCallback {
    public final s95 a;

    public r95(s95 s95Var) {
        this.a = s95Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            s95 s95Var = this.a;
            if (!s95Var.f) {
                if (i == 5) {
                    s95Var.c("AUTH_CANCELED");
                } else {
                    s95Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(fi6.M0(2131742669, null));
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
        s95 s95Var = this.a;
        if (!s95Var.f) {
            s95Var.c(null);
        }
    }
}

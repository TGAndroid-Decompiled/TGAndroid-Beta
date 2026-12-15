package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class t95 extends FingerprintManager.AuthenticationCallback {
    public final u95 a;

    public t95(u95 u95Var) {
        this.a = u95Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            u95 u95Var = this.a;
            if (!u95Var.f) {
                if (i == 5) {
                    u95Var.c("AUTH_CANCELED");
                } else {
                    u95Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(hi6.M0(2131742669, null));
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
        u95 u95Var = this.a;
        if (!u95Var.f) {
            u95Var.c(null);
        }
    }
}

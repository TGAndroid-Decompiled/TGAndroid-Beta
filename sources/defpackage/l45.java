package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class l45 extends FingerprintManager.AuthenticationCallback {
    public final m45 a;

    public l45(m45 m45Var) {
        this.a = m45Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            m45 m45Var = this.a;
            if (!m45Var.f) {
                if (i == 5) {
                    m45Var.c("AUTH_CANCELED");
                } else {
                    m45Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(sc6.M0(2131742759, null));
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
        m45 m45Var = this.a;
        if (!m45Var.f) {
            m45Var.c(null);
        }
    }
}

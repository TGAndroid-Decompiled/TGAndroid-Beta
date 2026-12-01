package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class bk4 extends FingerprintManager.AuthenticationCallback {
    public final oed a;

    public bk4(oed oedVar) {
        this.a = oedVar;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((f50) this.a.a).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((f50) this.a.a).c.a;
        if (weakReference.get() != null && ((xj0) weakReference.get()).l) {
            xj0 xj0Var = (xj0) weakReference.get();
            bn7 bn7Var = xj0Var.s;
            if (bn7Var == null) {
                bn7Var = new bn7();
                xj0Var.s = bn7Var;
            }
            xj0.f(bn7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((f50) this.a.a).c.a;
        if (weakReference.get() != null) {
            xj0 xj0Var = (xj0) weakReference.get();
            bn7 bn7Var = xj0Var.r;
            if (bn7Var == null) {
                bn7Var = new bn7();
                xj0Var.r = bn7Var;
            }
            xj0.f(bn7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        oed oedVar = this.a;
        un3 f = ck4.f(ck4.b(authenticationResult));
        oedVar.getClass();
        sj0 sj0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                sj0Var = new sj0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    sj0Var = new sj0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        sj0Var = new sj0(mac);
                    }
                }
            }
        }
        ((f50) oedVar.a).c.b(new rj0(sj0Var, 2));
    }
}

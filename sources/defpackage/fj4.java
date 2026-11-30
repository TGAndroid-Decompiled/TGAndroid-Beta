package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class fj4 extends FingerprintManager.AuthenticationCallback {
    public final pdd a;

    public fj4(pdd pddVar) {
        this.a = pddVar;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((v40) this.a.b).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((v40) this.a.b).c.a;
        if (weakReference.get() != null && ((mj0) weakReference.get()).l) {
            mj0 mj0Var = (mj0) weakReference.get();
            cm7 cm7Var = mj0Var.s;
            if (cm7Var == null) {
                cm7Var = new cm7();
                mj0Var.s = cm7Var;
            }
            mj0.f(cm7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((v40) this.a.b).c.a;
        if (weakReference.get() != null) {
            mj0 mj0Var = (mj0) weakReference.get();
            cm7 cm7Var = mj0Var.r;
            if (cm7Var == null) {
                cm7Var = new cm7();
                mj0Var.r = cm7Var;
            }
            mj0.f(cm7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        pdd pddVar = this.a;
        cn3 f = gj4.f(gj4.b(authenticationResult));
        pddVar.getClass();
        hj0 hj0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                hj0Var = new hj0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    hj0Var = new hj0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        hj0Var = new hj0(mac);
                    }
                }
            }
        }
        ((v40) pddVar.b).c.b(new gj0(hj0Var, 2));
    }
}

package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class qq4 extends FingerprintManager.AuthenticationCallback {
    public final mgf a;

    public qq4(mgf mgfVar) {
        this.a = mgfVar;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((n70) this.a.b).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((n70) this.a.b).c.a;
        if (weakReference.get() != null && ((em0) weakReference.get()).l) {
            em0 em0Var = (em0) weakReference.get();
            lx7 lx7Var = em0Var.s;
            if (lx7Var == null) {
                lx7Var = new lx7();
                em0Var.s = lx7Var;
            }
            em0.f(lx7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((n70) this.a.b).c.a;
        if (weakReference.get() != null) {
            em0 em0Var = (em0) weakReference.get();
            lx7 lx7Var = em0Var.r;
            if (lx7Var == null) {
                lx7Var = new lx7();
                em0Var.r = lx7Var;
            }
            em0.f(lx7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        mgf mgfVar = this.a;
        t63 f = rq4.f(rq4.b(authenticationResult));
        mgfVar.getClass();
        zl0 zl0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                zl0Var = new zl0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    zl0Var = new zl0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        zl0Var = new zl0(mac);
                    }
                }
            }
        }
        ((n70) mgfVar.b).c.b(new yl0(zl0Var, 2));
    }
}

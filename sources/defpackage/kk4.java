package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class kk4 extends FingerprintManager.AuthenticationCallback {
    public final tq9 a;

    public kk4(tq9 tq9Var) {
        this.a = tq9Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((s60) this.a.b).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((s60) this.a.b).c.a;
        if (weakReference.get() != null && ((el0) weakReference.get()).l) {
            el0 el0Var = (el0) weakReference.get();
            hn7 hn7Var = el0Var.s;
            if (hn7Var == null) {
                hn7Var = new hn7();
                el0Var.s = hn7Var;
            }
            el0.f(hn7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((s60) this.a.b).c.a;
        if (weakReference.get() != null) {
            el0 el0Var = (el0) weakReference.get();
            hn7 hn7Var = el0Var.r;
            if (hn7Var == null) {
                hn7Var = new hn7();
                el0Var.r = hn7Var;
            }
            el0.f(hn7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        tq9 tq9Var = this.a;
        oh2 f = lk4.f(lk4.b(authenticationResult));
        tq9Var.getClass();
        zk0 zk0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                zk0Var = new zk0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    zk0Var = new zk0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        zk0Var = new zk0(mac);
                    }
                }
            }
        }
        ((s60) tq9Var.b).c.b(new yk0(zk0Var, 2));
    }
}

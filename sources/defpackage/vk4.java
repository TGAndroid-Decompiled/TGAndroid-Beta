package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class vk4 extends FingerprintManager.AuthenticationCallback {
    public final rfd a;

    public vk4(rfd rfdVar) {
        this.a = rfdVar;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((t50) this.a.a).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((t50) this.a.a).c.a;
        if (weakReference.get() != null && ((lk0) weakReference.get()).l) {
            lk0 lk0Var = (lk0) weakReference.get();
            sn7 sn7Var = lk0Var.s;
            if (sn7Var == null) {
                sn7Var = new sn7();
                lk0Var.s = sn7Var;
            }
            lk0.f(sn7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((t50) this.a.a).c.a;
        if (weakReference.get() != null) {
            lk0 lk0Var = (lk0) weakReference.get();
            sn7 sn7Var = lk0Var.r;
            if (sn7Var == null) {
                sn7Var = new sn7();
                lk0Var.r = sn7Var;
            }
            lk0.f(sn7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        rfd rfdVar = this.a;
        oo3 f = wk4.f(wk4.b(authenticationResult));
        rfdVar.getClass();
        gk0 gk0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                gk0Var = new gk0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    gk0Var = new gk0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        gk0Var = new gk0(mac);
                    }
                }
            }
        }
        ((t50) rfdVar.a).c.b(new fk0(gk0Var, 2));
    }
}

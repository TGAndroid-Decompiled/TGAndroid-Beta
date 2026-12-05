package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class fl4 extends FingerprintManager.AuthenticationCallback {
    public final ghd a;

    public fl4(ghd ghdVar) {
        this.a = ghdVar;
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
            do7 do7Var = lk0Var.s;
            if (do7Var == null) {
                do7Var = new do7();
                lk0Var.s = do7Var;
            }
            lk0.f(do7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((t50) this.a.a).c.a;
        if (weakReference.get() != null) {
            lk0 lk0Var = (lk0) weakReference.get();
            do7 do7Var = lk0Var.r;
            if (do7Var == null) {
                do7Var = new do7();
                lk0Var.r = do7Var;
            }
            lk0.f(do7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        ghd ghdVar = this.a;
        oo3 f = gl4.f(gl4.b(authenticationResult));
        ghdVar.getClass();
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
        ((t50) ghdVar.a).c.b(new fk0(gk0Var, 2));
    }
}

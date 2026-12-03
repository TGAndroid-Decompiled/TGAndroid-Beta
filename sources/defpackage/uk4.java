package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class uk4 extends FingerprintManager.AuthenticationCallback {
    public final rfd a;

    public uk4(rfd rfdVar) {
        this.a = rfdVar;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((s50) this.a.a).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((s50) this.a.a).c.a;
        if (weakReference.get() != null && ((kk0) weakReference.get()).l) {
            kk0 kk0Var = (kk0) weakReference.get();
            rn7 rn7Var = kk0Var.s;
            if (rn7Var == null) {
                rn7Var = new rn7();
                kk0Var.s = rn7Var;
            }
            kk0.f(rn7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((s50) this.a.a).c.a;
        if (weakReference.get() != null) {
            kk0 kk0Var = (kk0) weakReference.get();
            rn7 rn7Var = kk0Var.r;
            if (rn7Var == null) {
                rn7Var = new rn7();
                kk0Var.r = rn7Var;
            }
            kk0.f(rn7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        rfd rfdVar = this.a;
        no3 f = vk4.f(vk4.b(authenticationResult));
        rfdVar.getClass();
        fk0 fk0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                fk0Var = new fk0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    fk0Var = new fk0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        fk0Var = new fk0(mac);
                    }
                }
            }
        }
        ((s50) rfdVar.a).c.b(new ek0(fk0Var, 2));
    }
}

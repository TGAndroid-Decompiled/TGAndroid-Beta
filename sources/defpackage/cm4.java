package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class cm4 extends FingerprintManager.AuthenticationCallback {
    public final ekd a;

    public cm4(ekd ekdVar) {
        this.a = ekdVar;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((e60) this.a.a).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((e60) this.a.a).c.a;
        if (weakReference.get() != null && ((wk0) weakReference.get()).l) {
            wk0 wk0Var = (wk0) weakReference.get();
            fq7 fq7Var = wk0Var.s;
            if (fq7Var == null) {
                fq7Var = new fq7();
                wk0Var.s = fq7Var;
            }
            wk0.f(fq7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((e60) this.a.a).c.a;
        if (weakReference.get() != null) {
            wk0 wk0Var = (wk0) weakReference.get();
            fq7 fq7Var = wk0Var.r;
            if (fq7Var == null) {
                fq7Var = new fq7();
                wk0Var.r = fq7Var;
            }
            wk0.f(fq7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        ekd ekdVar = this.a;
        lp3 f = dm4.f(dm4.b(authenticationResult));
        ekdVar.getClass();
        rk0 rk0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                rk0Var = new rk0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    rk0Var = new rk0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        rk0Var = new rk0(mac);
                    }
                }
            }
        }
        ((e60) ekdVar.a).c.b(new qk0(rk0Var, 2));
    }
}

package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class bm4 extends FingerprintManager.AuthenticationCallback {
    public final akd a;

    public bm4(akd akdVar) {
        this.a = akdVar;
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
            cq7 cq7Var = wk0Var.s;
            if (cq7Var == null) {
                cq7Var = new cq7();
                wk0Var.s = cq7Var;
            }
            wk0.f(cq7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((e60) this.a.a).c.a;
        if (weakReference.get() != null) {
            wk0 wk0Var = (wk0) weakReference.get();
            cq7 cq7Var = wk0Var.r;
            if (cq7Var == null) {
                cq7Var = new cq7();
                wk0Var.r = cq7Var;
            }
            wk0.f(cq7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        akd akdVar = this.a;
        lp3 f = cm4.f(cm4.b(authenticationResult));
        akdVar.getClass();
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
        ((e60) akdVar.a).c.b(new qk0(rk0Var, 2));
    }
}

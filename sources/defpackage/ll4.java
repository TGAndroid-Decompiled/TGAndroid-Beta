package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class ll4 extends FingerprintManager.AuthenticationCallback {
    public final xhd a;

    public ll4(xhd xhdVar) {
        this.a = xhdVar;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((d60) this.a.a).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((d60) this.a.a).c.a;
        if (weakReference.get() != null && ((wk0) weakReference.get()).l) {
            wk0 wk0Var = (wk0) weakReference.get();
            dp7 dp7Var = wk0Var.s;
            if (dp7Var == null) {
                dp7Var = new dp7();
                wk0Var.s = dp7Var;
            }
            wk0.f(dp7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((d60) this.a.a).c.a;
        if (weakReference.get() != null) {
            wk0 wk0Var = (wk0) weakReference.get();
            dp7 dp7Var = wk0Var.r;
            if (dp7Var == null) {
                dp7Var = new dp7();
                wk0Var.r = dp7Var;
            }
            wk0.f(dp7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        xhd xhdVar = this.a;
        wo3 f = ml4.f(ml4.b(authenticationResult));
        xhdVar.getClass();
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
        ((d60) xhdVar.a).c.b(new qk0(rk0Var, 2));
    }
}

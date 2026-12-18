package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class tp4 extends FingerprintManager.AuthenticationCallback {
    public final sud a;

    public tp4(sud sudVar) {
        this.a = sudVar;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((p60) this.a.b).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((p60) this.a.b).c.a;
        if (weakReference.get() != null && ((hl0) weakReference.get()).l) {
            hl0 hl0Var = (hl0) weakReference.get();
            ew7 ew7Var = hl0Var.s;
            if (ew7Var == null) {
                ew7Var = new ew7();
                hl0Var.s = ew7Var;
            }
            hl0.f(ew7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((p60) this.a.b).c.a;
        if (weakReference.get() != null) {
            hl0 hl0Var = (hl0) weakReference.get();
            ew7 ew7Var = hl0Var.r;
            if (ew7Var == null) {
                ew7Var = new ew7();
                hl0Var.r = ew7Var;
            }
            hl0.f(ew7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        sud sudVar = this.a;
        re3 f = up4.f(up4.b(authenticationResult));
        sudVar.getClass();
        cl0 cl0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                cl0Var = new cl0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    cl0Var = new cl0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        cl0Var = new cl0(mac);
                    }
                }
            }
        }
        ((p60) sudVar.b).c.b(new bl0(cl0Var, 2));
    }
}

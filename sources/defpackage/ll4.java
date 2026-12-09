package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class ll4 extends FingerprintManager.AuthenticationCallback {
    public final fid a;

    public ll4(fid fidVar) {
        this.a = fidVar;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((d60) this.a.b).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((d60) this.a.b).c.a;
        if (weakReference.get() != null && ((vk0) weakReference.get()).l) {
            vk0 vk0Var = (vk0) weakReference.get();
            qp7 qp7Var = vk0Var.s;
            if (qp7Var == null) {
                qp7Var = new qp7();
                vk0Var.s = qp7Var;
            }
            vk0.f(qp7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((d60) this.a.b).c.a;
        if (weakReference.get() != null) {
            vk0 vk0Var = (vk0) weakReference.get();
            qp7 qp7Var = vk0Var.r;
            if (qp7Var == null) {
                qp7Var = new qp7();
                vk0Var.r = qp7Var;
            }
            vk0.f(qp7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        fid fidVar = this.a;
        xo3 f = ml4.f(ml4.b(authenticationResult));
        fidVar.getClass();
        qk0 qk0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                qk0Var = new qk0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    qk0Var = new qk0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        qk0Var = new qk0(mac);
                    }
                }
            }
        }
        ((d60) fidVar.b).c.b(new pk0(qk0Var, 2));
    }
}

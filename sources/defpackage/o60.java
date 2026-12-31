package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class o60 extends BiometricPrompt$AuthenticationCallback {
    public final r60 a;

    public o60(r60 r60Var) {
        this.a = r60Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((cl0) this.a).a;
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

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        zk0 zk0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = r43.d(cryptoObject);
            if (d != null) {
                zk0Var = new zk0(d);
            } else {
                Signature f = r43.f(cryptoObject);
                if (f != null) {
                    zk0Var = new zk0(f);
                } else {
                    Mac e = r43.e(cryptoObject);
                    if (e != null) {
                        zk0Var = new zk0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = s43.b(cryptoObject)) != null) {
                        zk0Var = new zk0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = q60.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new yk0(zk0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}

package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class j70 extends BiometricPrompt$AuthenticationCallback {
    public final m70 a;

    public j70(m70 m70Var) {
        this.a = m70Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((cm0) this.a).a;
        if (weakReference.get() != null && ((em0) weakReference.get()).l) {
            em0 em0Var = (em0) weakReference.get();
            lx7 lx7Var = em0Var.s;
            if (lx7Var == null) {
                lx7Var = new lx7();
                em0Var.s = lx7Var;
            }
            em0.f(lx7Var, Boolean.TRUE);
        }
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        zl0 zl0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = b93.d(cryptoObject);
            if (d != null) {
                zl0Var = new zl0(d);
            } else {
                Signature f = b93.f(cryptoObject);
                if (f != null) {
                    zl0Var = new zl0(f);
                } else {
                    Mac e = b93.e(cryptoObject);
                    if (e != null) {
                        zl0Var = new zl0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = c93.b(cryptoObject)) != null) {
                        zl0Var = new zl0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = l70.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new yl0(zl0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}

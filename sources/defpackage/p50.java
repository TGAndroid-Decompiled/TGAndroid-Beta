package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class p50 extends BiometricPrompt$AuthenticationCallback {
    public final s50 a;

    public p50(s50 s50Var) {
        this.a = s50Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((jk0) this.a).a;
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

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        gk0 gk0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = i63.d(cryptoObject);
            if (d != null) {
                gk0Var = new gk0(d);
            } else {
                Signature f = i63.f(cryptoObject);
                if (f != null) {
                    gk0Var = new gk0(f);
                } else {
                    Mac e = i63.e(cryptoObject);
                    if (e != null) {
                        gk0Var = new gk0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = j63.b(cryptoObject)) != null) {
                        gk0Var = new gk0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = r50.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new fk0(gk0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}

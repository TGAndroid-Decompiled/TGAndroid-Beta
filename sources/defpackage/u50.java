package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class u50 extends BiometricPrompt$AuthenticationCallback {
    public final x50 a;

    public u50(x50 x50Var) {
        this.a = x50Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((ok0) this.a).a;
        if (weakReference.get() != null && ((qk0) weakReference.get()).l) {
            qk0 qk0Var = (qk0) weakReference.get();
            jo7 jo7Var = qk0Var.s;
            if (jo7Var == null) {
                jo7Var = new jo7();
                qk0Var.s = jo7Var;
            }
            qk0.f(jo7Var, Boolean.TRUE);
        }
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        lk0 lk0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = l63.d(cryptoObject);
            if (d != null) {
                lk0Var = new lk0(d);
            } else {
                Signature f = l63.f(cryptoObject);
                if (f != null) {
                    lk0Var = new lk0(f);
                } else {
                    Mac e = l63.e(cryptoObject);
                    if (e != null) {
                        lk0Var = new lk0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = m63.b(cryptoObject)) != null) {
                        lk0Var = new lk0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = w50.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new kk0(lk0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}

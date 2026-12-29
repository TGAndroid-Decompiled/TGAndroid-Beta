package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class t60 extends BiometricPrompt$AuthenticationCallback {
    public final w60 a;

    public t60(w60 w60Var) {
        this.a = w60Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((il0) this.a).a;
        if (weakReference.get() != null && ((kl0) weakReference.get()).l) {
            kl0 kl0Var = (kl0) weakReference.get();
            mr7 mr7Var = kl0Var.s;
            if (mr7Var == null) {
                mr7Var = new mr7();
                kl0Var.s = mr7Var;
            }
            kl0.f(mr7Var, Boolean.TRUE);
        }
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        fl0 fl0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = g63.d(cryptoObject);
            if (d != null) {
                fl0Var = new fl0(d);
            } else {
                Signature f = g63.f(cryptoObject);
                if (f != null) {
                    fl0Var = new fl0(f);
                } else {
                    Mac e = g63.e(cryptoObject);
                    if (e != null) {
                        fl0Var = new fl0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = h63.b(cryptoObject)) != null) {
                        fl0Var = new fl0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = v60.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new el0(fl0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}

package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class a60 extends BiometricPrompt$AuthenticationCallback {
    public final d60 a;

    public a60(d60 d60Var) {
        this.a = d60Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((tk0) this.a).a;
        if (weakReference.get() != null && ((vk0) weakReference.get()).l) {
            vk0 vk0Var = (vk0) weakReference.get();
            hr7 hr7Var = vk0Var.s;
            if (hr7Var == null) {
                hr7Var = new hr7();
                vk0Var.s = hr7Var;
            }
            vk0.f(hr7Var, Boolean.TRUE);
        }
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        qk0 qk0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = y63.d(cryptoObject);
            if (d != null) {
                qk0Var = new qk0(d);
            } else {
                Signature f = y63.f(cryptoObject);
                if (f != null) {
                    qk0Var = new qk0(f);
                } else {
                    Mac e = y63.e(cryptoObject);
                    if (e != null) {
                        qk0Var = new qk0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = z63.b(cryptoObject)) != null) {
                        qk0Var = new qk0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = c60.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new pk0(qk0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}

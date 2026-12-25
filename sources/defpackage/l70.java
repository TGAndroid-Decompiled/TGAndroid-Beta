package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class l70 extends BiometricPrompt$AuthenticationCallback {
    public final o70 a;

    public l70(o70 o70Var) {
        this.a = o70Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((fm0) this.a).a;
        if (weakReference.get() != null && ((hm0) weakReference.get()).l) {
            hm0 hm0Var = (hm0) weakReference.get();
            bx7 bx7Var = hm0Var.s;
            if (bx7Var == null) {
                bx7Var = new bx7();
                hm0Var.s = bx7Var;
            }
            hm0.f(bx7Var, Boolean.TRUE);
        }
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        cm0 cm0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = i93.d(cryptoObject);
            if (d != null) {
                cm0Var = new cm0(d);
            } else {
                Signature f = i93.f(cryptoObject);
                if (f != null) {
                    cm0Var = new cm0(f);
                } else {
                    Mac e = i93.e(cryptoObject);
                    if (e != null) {
                        cm0Var = new cm0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = j93.b(cryptoObject)) != null) {
                        cm0Var = new cm0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = n70.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new bm0(cm0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}

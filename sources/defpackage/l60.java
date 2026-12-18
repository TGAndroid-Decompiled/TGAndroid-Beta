package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class l60 extends BiometricPrompt$AuthenticationCallback {
    public final o60 a;

    public l60(o60 o60Var) {
        this.a = o60Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((fl0) this.a).a;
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

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        cl0 cl0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = g83.d(cryptoObject);
            if (d != null) {
                cl0Var = new cl0(d);
            } else {
                Signature f = g83.f(cryptoObject);
                if (f != null) {
                    cl0Var = new cl0(f);
                } else {
                    Mac e = g83.e(cryptoObject);
                    if (e != null) {
                        cl0Var = new cl0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = h83.b(cryptoObject)) != null) {
                        cl0Var = new cl0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = n60.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new bl0(cl0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}

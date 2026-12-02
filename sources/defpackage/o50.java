package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class o50 extends BiometricPrompt$AuthenticationCallback {
    public final r50 a;

    public o50(r50 r50Var) {
        this.a = r50Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((ik0) this.a).a;
        if (weakReference.get() != null && ((kk0) weakReference.get()).l) {
            kk0 kk0Var = (kk0) weakReference.get();
            sn7 sn7Var = kk0Var.s;
            if (sn7Var == null) {
                sn7Var = new sn7();
                kk0Var.s = sn7Var;
            }
            kk0.f(sn7Var, Boolean.TRUE);
        }
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        fk0 fk0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = h63.d(cryptoObject);
            if (d != null) {
                fk0Var = new fk0(d);
            } else {
                Signature f = h63.f(cryptoObject);
                if (f != null) {
                    fk0Var = new fk0(f);
                } else {
                    Mac e = h63.e(cryptoObject);
                    if (e != null) {
                        fk0Var = new fk0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = i63.b(cryptoObject)) != null) {
                        fk0Var = new fk0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = q50.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new ek0(fk0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}

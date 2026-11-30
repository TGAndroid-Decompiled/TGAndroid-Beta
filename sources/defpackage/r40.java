package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class r40 extends BiometricPrompt$AuthenticationCallback {
    public final u40 a;

    public r40(u40 u40Var) {
        this.a = u40Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((kj0) this.a).a;
        if (weakReference.get() != null && ((mj0) weakReference.get()).l) {
            mj0 mj0Var = (mj0) weakReference.get();
            cm7 cm7Var = mj0Var.s;
            if (cm7Var == null) {
                cm7Var = new cm7();
                mj0Var.s = cm7Var;
            }
            mj0.f(cm7Var, Boolean.TRUE);
        }
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        hj0 hj0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = t43.d(cryptoObject);
            if (d != null) {
                hj0Var = new hj0(d);
            } else {
                Signature f = t43.f(cryptoObject);
                if (f != null) {
                    hj0Var = new hj0(f);
                } else {
                    Mac e = t43.e(cryptoObject);
                    if (e != null) {
                        hj0Var = new hj0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = u43.b(cryptoObject)) != null) {
                        hj0Var = new hj0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = t40.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new gj0(hj0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}

package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class r50 extends BiometricPrompt$AuthenticationCallback {
    public final u50 a;

    public r50(u50 u50Var) {
        this.a = u50Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((kk0) this.a).a;
        if (weakReference.get() != null && ((mk0) weakReference.get()).l) {
            mk0 mk0Var = (mk0) weakReference.get();
            vl7 vl7Var = mk0Var.s;
            if (vl7Var == null) {
                vl7Var = new vl7();
                mk0Var.s = vl7Var;
            }
            mk0.f(vl7Var, Boolean.TRUE);
        }
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        hk0 hk0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = p53.d(cryptoObject);
            if (d != null) {
                hk0Var = new hk0(d);
            } else {
                Signature f = p53.f(cryptoObject);
                if (f != null) {
                    hk0Var = new hk0(f);
                } else {
                    Mac e = p53.e(cryptoObject);
                    if (e != null) {
                        hk0Var = new hk0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = q53.b(cryptoObject)) != null) {
                        hk0Var = new hk0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = t50.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new gk0(hk0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}

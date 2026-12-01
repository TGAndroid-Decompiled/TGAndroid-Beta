package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class b50 extends BiometricPrompt$AuthenticationCallback {
    public final e50 a;

    public b50(e50 e50Var) {
        this.a = e50Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((vj0) this.a).a;
        if (weakReference.get() != null && ((xj0) weakReference.get()).l) {
            xj0 xj0Var = (xj0) weakReference.get();
            cn7 cn7Var = xj0Var.s;
            if (cn7Var == null) {
                cn7Var = new cn7();
                xj0Var.s = cn7Var;
            }
            xj0.f(cn7Var, Boolean.TRUE);
        }
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        sj0 sj0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = o53.d(cryptoObject);
            if (d != null) {
                sj0Var = new sj0(d);
            } else {
                Signature f = o53.f(cryptoObject);
                if (f != null) {
                    sj0Var = new sj0(f);
                } else {
                    Mac e = o53.e(cryptoObject);
                    if (e != null) {
                        sj0Var = new sj0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = p53.b(cryptoObject)) != null) {
                        sj0Var = new sj0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = d50.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new rj0(sj0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}

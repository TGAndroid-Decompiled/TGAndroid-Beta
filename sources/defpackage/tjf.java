package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class tjf {
    public static void a(int i, int i2, Intent intent, Executor executor, e63 e63Var, CancellationSignal cancellationSignal) {
        v35 v35Var;
        String string;
        Bundle bundle;
        boolean z = o63.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        j63 j63Var = o63.a;
        if (i2 != -1) {
            s35 r35Var = new r35(v2f.a(i2), (byte) 2);
            if (i2 == 0) {
                r35Var = new p35("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!b73.a(cancellationSignal)) {
                executor.execute(new x63(e63Var, r35Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!b73.a(cancellationSignal)) {
                executor.execute(new h53(e63Var, (byte) 10));
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            s35 s35Var = null;
            if (i3 >= 34) {
                v35Var = u4.e(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    v35Var = null;
                } else {
                    v35Var = new v35(o2f.a(string, bundle));
                }
            }
            if (v35Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b73.a(cancellationSignal)) {
                    executor.execute(new of9(e63Var, v35Var, (byte) 25));
                    return;
                }
                return;
            }
            if (i3 >= 34) {
                s35Var = u4.d(intent);
            } else {
                int i4 = s35.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        s35Var = a0f.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        nn6.k("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (b73.a(cancellationSignal)) {
                return;
            }
            executor.execute(new x63(e63Var, s35Var, (byte) 1));
        }
    }
}

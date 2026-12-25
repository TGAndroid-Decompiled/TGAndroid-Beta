package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class alf {
    public static void a(int i, int i2, Intent intent, Executor executor, g73 g73Var, CancellationSignal cancellationSignal) {
        x45 x45Var;
        String string;
        Bundle bundle;
        boolean z = q73.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        l73 l73Var = q73.a;
        if (i2 != -1) {
            u45 t45Var = new t45(f4f.a(i2), (byte) 2);
            if (i2 == 0) {
                t45Var = new r45("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!d83.a(cancellationSignal)) {
                executor.execute(new z73(g73Var, t45Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!d83.a(cancellationSignal)) {
                executor.execute(new i63(g73Var, (byte) 10));
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            u45 u45Var = null;
            if (i3 >= 34) {
                x45Var = u4.e(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    x45Var = null;
                } else {
                    x45Var = new x45(z3f.a(string, bundle));
                }
            }
            if (x45Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!d83.a(cancellationSignal)) {
                    executor.execute(new jg9(g73Var, x45Var, (byte) 25));
                    return;
                }
                return;
            }
            if (i3 >= 34) {
                u45Var = u4.d(intent);
            } else {
                int i4 = u45.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        u45Var = k1f.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        to6.k("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (d83.a(cancellationSignal)) {
                return;
            }
            executor.execute(new z73(g73Var, u45Var, (byte) 1));
        }
    }
}

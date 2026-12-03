package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class e4f {
    public static void a(int i, int i2, Intent intent, Executor executor, e43 e43Var, CancellationSignal cancellationSignal) {
        jy4 jy4Var;
        String string;
        Bundle bundle;
        boolean z = o43.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        j43 j43Var = o43.a;
        if (i2 != -1) {
            gy4 fy4Var = new fy4(ome.a(i2), (byte) 2);
            if (i2 == 0) {
                fy4Var = new dy4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!c53.a(cancellationSignal)) {
                executor.execute(new y43(e43Var, fy4Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!c53.a(cancellationSignal)) {
                executor.execute(new h33(e43Var, (byte) 10));
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            gy4 gy4Var = null;
            if (i3 >= 34) {
                jy4Var = u4.d(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    jy4Var = null;
                } else {
                    jy4Var = new jy4(jme.a(string, bundle));
                }
            }
            if (jy4Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a(cancellationSignal)) {
                    executor.execute(new r49(e43Var, jy4Var, (byte) 23));
                    return;
                }
                return;
            }
            if (i3 >= 34) {
                gy4Var = u4.c(intent);
            } else {
                int i4 = gy4.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        gy4Var = dke.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        nf6.i("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new y43(e43Var, gy4Var, (byte) 1));
        }
    }
}

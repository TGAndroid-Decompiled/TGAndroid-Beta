package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class f0f {
    public static void a(int i, int i2, Intent intent, Executor executor, q23 q23Var, CancellationSignal cancellationSignal) {
        yv4 yv4Var;
        String string;
        Bundle bundle;
        boolean z = z23.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        u23 u23Var = z23.a;
        if (i2 != -1) {
            vv4 uv4Var = new uv4(yhe.a(i2), (byte) 2);
            if (i2 == 0) {
                uv4Var = new sv4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!m33.a(cancellationSignal)) {
                executor.execute(new i33(q23Var, uv4Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!m33.a(cancellationSignal)) {
                executor.execute(new t13(q23Var, (byte) 10));
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            vv4 vv4Var = null;
            if (i3 >= 34) {
                yv4Var = u4.d(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    yv4Var = null;
                } else {
                    yv4Var = new yv4(she.a(string, bundle));
                }
            }
            if (yv4Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a(cancellationSignal)) {
                    executor.execute(new v19(q23Var, yv4Var, (byte) 21));
                    return;
                }
                return;
            }
            if (i3 >= 34) {
                vv4Var = u4.c(intent);
            } else {
                int i4 = vv4.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        vv4Var = q1e.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        kr5.i("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (m33.a(cancellationSignal)) {
                return;
            }
            executor.execute(new i33(q23Var, vv4Var, (byte) 1));
        }
    }
}

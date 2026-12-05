package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class b6f {
    public static void a(int i, int i2, Intent intent, Executor executor, f43 f43Var, CancellationSignal cancellationSignal) {
        ty4 ty4Var;
        String string;
        Bundle bundle;
        boolean z = p43.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        k43 k43Var = p43.a;
        if (i2 != -1) {
            qy4 py4Var = new py4(doe.a(i2), (byte) 2);
            if (i2 == 0) {
                py4Var = new ny4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!c53.a(cancellationSignal)) {
                executor.execute(new y43(f43Var, py4Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!c53.a(cancellationSignal)) {
                executor.execute(new h33(f43Var, (byte) 10));
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            qy4 qy4Var = null;
            if (i3 >= 34) {
                ty4Var = u4.d(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    ty4Var = null;
                } else {
                    ty4Var = new ty4(yne.a(string, bundle));
                }
            }
            if (ty4Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!c53.a(cancellationSignal)) {
                    executor.execute(new hi9(f43Var, ty4Var, (byte) 3));
                    return;
                }
                return;
            }
            if (i3 >= 34) {
                qy4Var = u4.c(intent);
            } else {
                int i4 = qy4.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        qy4Var = sle.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        zf6.i("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new y43(f43Var, qy4Var, (byte) 1));
        }
    }
}

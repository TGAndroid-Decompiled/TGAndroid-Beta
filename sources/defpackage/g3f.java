package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class g3f {
    public static void a(int i, int i2, Intent intent, Executor executor, l33 l33Var, CancellationSignal cancellationSignal) {
        qx4 qx4Var;
        String string;
        Bundle bundle;
        boolean z = v33.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        q33 q33Var = v33.a;
        if (i2 != -1) {
            nx4 mx4Var = new mx4(ple.a(i2), (byte) 2);
            if (i2 == 0) {
                mx4Var = new kx4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!j43.a(cancellationSignal)) {
                executor.execute(new f43(l33Var, mx4Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!j43.a(cancellationSignal)) {
                executor.execute(new o23(l33Var, (byte) 10));
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            nx4 nx4Var = null;
            if (i3 >= 34) {
                qx4Var = u4.d(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    qx4Var = null;
                } else {
                    qx4Var = new qx4(kle.a(string, bundle));
                }
            }
            if (qx4Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j43.a(cancellationSignal)) {
                    executor.execute(new f49(l33Var, qx4Var, (byte) 22));
                    return;
                }
                return;
            }
            if (i3 >= 34) {
                nx4Var = u4.c(intent);
            } else {
                int i4 = nx4.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        nx4Var = eje.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        ue6.j("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (j43.a(cancellationSignal)) {
                return;
            }
            executor.execute(new f43(l33Var, nx4Var, (byte) 1));
        }
    }
}

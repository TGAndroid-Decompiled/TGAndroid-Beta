package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class d9f {
    public static void a(int i, int i2, Intent intent, Executor executor, a53 a53Var, CancellationSignal cancellationSignal) {
        uz4 uz4Var;
        String string;
        Bundle bundle;
        boolean z = k53.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        f53 f53Var = k53.a;
        if (i2 != -1) {
            rz4 qz4Var = new qz4(fre.a(i2), (byte) 2);
            if (i2 == 0) {
                qz4Var = new oz4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!y53.a(cancellationSignal)) {
                executor.execute(new u53(a53Var, qz4Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!y53.a(cancellationSignal)) {
                executor.execute(new d43(a53Var, (byte) 10));
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            rz4 rz4Var = null;
            if (i3 >= 34) {
                uz4Var = u4.d(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    uz4Var = null;
                } else {
                    uz4Var = new uz4(bre.a(string, bundle));
                }
            }
            if (uz4Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y53.a(cancellationSignal)) {
                    executor.execute(new gk9(a53Var, uz4Var, (byte) 12));
                    return;
                }
                return;
            }
            if (i3 >= 34) {
                rz4Var = u4.c(intent);
            } else {
                int i4 = rz4.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        rz4Var = woe.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        ji6.j("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (y53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new u53(a53Var, rz4Var, (byte) 1));
        }
    }
}

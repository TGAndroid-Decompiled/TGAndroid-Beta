package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class f6f {
    public static void a(int i, int i2, Intent intent, Executor executor, j43 j43Var, CancellationSignal cancellationSignal) {
        zy4 zy4Var;
        String string;
        Bundle bundle;
        boolean z = s43.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        n43 n43Var = s43.a;
        if (i2 != -1) {
            wy4 vy4Var = new vy4(joe.a(i2), (byte) 2);
            if (i2 == 0) {
                vy4Var = new ty4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!g53.a(cancellationSignal)) {
                executor.execute(new c53(j43Var, vy4Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!g53.a(cancellationSignal)) {
                executor.execute(new m33(j43Var, (byte) 10));
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            wy4 wy4Var = null;
            if (i3 >= 34) {
                zy4Var = u4.d(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    zy4Var = null;
                } else {
                    zy4Var = new zy4(eoe.a(string, bundle));
                }
            }
            if (zy4Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!g53.a(cancellationSignal)) {
                    executor.execute(new si9(j43Var, zy4Var, (byte) 3));
                    return;
                }
                return;
            }
            if (i3 >= 34) {
                wy4Var = u4.c(intent);
            } else {
                int i4 = wy4.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        wy4Var = yle.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        eg6.i("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (g53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new c53(j43Var, wy4Var, (byte) 1));
        }
    }
}

package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class h3f {
    public static void a(int i, int i2, Intent intent, Executor executor, l33 l33Var, CancellationSignal cancellationSignal) {
        px4 px4Var;
        String string;
        Bundle bundle;
        boolean z = v33.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        q33 q33Var = v33.a;
        if (i2 != -1) {
            mx4 lx4Var = new lx4(qle.a(i2), (byte) 2);
            if (i2 == 0) {
                lx4Var = new jx4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!j43.a(cancellationSignal)) {
                executor.execute(new f43(l33Var, lx4Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!j43.a(cancellationSignal)) {
                executor.execute(new o23(l33Var, (byte) 10));
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            mx4 mx4Var = null;
            if (i3 >= 34) {
                px4Var = u4.d(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    px4Var = null;
                } else {
                    px4Var = new px4(lle.a(string, bundle));
                }
            }
            if (px4Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j43.a(cancellationSignal)) {
                    executor.execute(new b49(l33Var, px4Var, (byte) 23));
                    return;
                }
                return;
            }
            if (i3 >= 34) {
                mx4Var = u4.c(intent);
            } else {
                int i4 = mx4.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        mx4Var = fje.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        te6.i("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (j43.a(cancellationSignal)) {
                return;
            }
            executor.execute(new f43(l33Var, mx4Var, (byte) 1));
        }
    }
}

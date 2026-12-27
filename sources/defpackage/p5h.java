package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class p5h {
    public static void a(int i, int i2, Intent intent, Executor executor, a73 a73Var, CancellationSignal cancellationSignal) {
        u45 u45Var;
        String string;
        Bundle bundle;
        boolean z = j73.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        int i3 = j73.d;
        if (i2 != -1) {
            r45 q45Var = new q45(uog.a(i2), (byte) 2);
            if (i2 == 0) {
                q45Var = new o45("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!w73.a(cancellationSignal)) {
                executor.execute(new s73(a73Var, q45Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!w73.a(cancellationSignal)) {
                executor.execute(new c63(a73Var, (byte) 10));
            }
        } else {
            int i4 = Build.VERSION.SDK_INT;
            r45 r45Var = null;
            if (i4 >= 34) {
                u45Var = u4.e(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    u45Var = null;
                } else {
                    u45Var = new u45(oog.a(string, bundle));
                }
            }
            if (u45Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!w73.a(cancellationSignal)) {
                    executor.execute(new wg9(a73Var, u45Var, (byte) 27));
                    return;
                }
                return;
            }
            if (i4 >= 34) {
                r45Var = u4.d(intent);
            } else {
                int i5 = r45.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        r45Var = zlg.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        po6.j("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (w73.a(cancellationSignal)) {
                return;
            }
            executor.execute(new s73(a73Var, r45Var, (byte) 1));
        }
    }
}

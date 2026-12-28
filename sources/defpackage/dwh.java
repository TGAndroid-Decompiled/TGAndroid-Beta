package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class dwh {
    public static void a(int i, int i2, Intent intent, Executor executor, c43 c43Var, CancellationSignal cancellationSignal) {
        t05 t05Var;
        String string;
        Bundle bundle;
        boolean z = m43.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        int i3 = m43.d;
        if (i2 != -1) {
            q05 p05Var = new p05(sfh.a(i2), (byte) 2);
            if (i2 == 0) {
                p05Var = new n05("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!a53.a(cancellationSignal)) {
                executor.execute(new w43(c43Var, p05Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!a53.a(cancellationSignal)) {
                executor.execute(new f33(c43Var, (byte) 10));
            }
        } else {
            int i4 = Build.VERSION.SDK_INT;
            q05 q05Var = null;
            if (i4 >= 34) {
                t05Var = u4.g(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    t05Var = null;
                } else {
                    t05Var = new t05(ofh.a(string, bundle));
                }
            }
            if (t05Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!a53.a(cancellationSignal)) {
                    executor.execute(new e89(c43Var, t05Var, (byte) 24));
                    return;
                }
                return;
            }
            if (i4 >= 34) {
                q05Var = u4.f(intent);
            } else {
                int i5 = q05.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        q05Var = mdh.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        ji6.l("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (a53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new w43(c43Var, q05Var, (byte) 1));
        }
    }
}

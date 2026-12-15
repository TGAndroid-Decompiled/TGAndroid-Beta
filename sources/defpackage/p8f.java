package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class p8f {
    public static void a(int i, int i2, Intent intent, Executor executor, a53 a53Var, CancellationSignal cancellationSignal) {
        pz4 pz4Var;
        String string;
        Bundle bundle;
        boolean z = k53.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        f53 f53Var = k53.a;
        if (i2 != -1) {
            mz4 lz4Var = new lz4(rqe.a(i2), (byte) 2);
            if (i2 == 0) {
                lz4Var = new jz4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!y53.a(cancellationSignal)) {
                executor.execute(new u53(a53Var, lz4Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!y53.a(cancellationSignal)) {
                executor.execute(new d43(a53Var, (byte) 10));
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            mz4 mz4Var = null;
            if (i3 >= 34) {
                pz4Var = u4.d(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    pz4Var = null;
                } else {
                    pz4Var = new pz4(nqe.a(string, bundle));
                }
            }
            if (pz4Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y53.a(cancellationSignal)) {
                    executor.execute(new ak9(a53Var, pz4Var, (byte) 11));
                    return;
                }
                return;
            }
            if (i3 >= 34) {
                mz4Var = u4.c(intent);
            } else {
                int i4 = mz4.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        mz4Var = ioe.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        ei6.j("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (y53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new u53(a53Var, mz4Var, (byte) 1));
        }
    }
}

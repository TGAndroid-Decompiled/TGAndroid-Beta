package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class fcf {
    public static void a(int i, int i2, Intent intent, Executor executor, w43 w43Var, CancellationSignal cancellationSignal) {
        yz4 yz4Var;
        String string;
        Bundle bundle;
        boolean z = g53.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        b53 b53Var = g53.a;
        if (i2 != -1) {
            vz4 uz4Var = new uz4(eue.a(i2), (byte) 2);
            if (i2 == 0) {
                uz4Var = new sz4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!t53.a(cancellationSignal)) {
                executor.execute(new p53(w43Var, uz4Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!t53.a(cancellationSignal)) {
                executor.execute(new z33(w43Var, (byte) 10));
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            vz4 vz4Var = null;
            if (i3 >= 34) {
                yz4Var = u4.d(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    yz4Var = null;
                } else {
                    yz4Var = new yz4(tte.a(string, bundle));
                }
            }
            if (yz4Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!t53.a(cancellationSignal)) {
                    executor.execute(new yc9(w43Var, yz4Var, (byte) 17));
                    return;
                }
                return;
            }
            if (i3 >= 34) {
                vz4Var = u4.c(intent);
            } else {
                int i4 = vz4.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        vz4Var = uie.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        vi6.i("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (t53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new p53(w43Var, vz4Var, (byte) 1));
        }
    }
}

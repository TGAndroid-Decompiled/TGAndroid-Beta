package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class d2f {
    public static void a(int i, int i2, Intent intent, Executor executor, s23 s23Var, CancellationSignal cancellationSignal) {
        tw4 tw4Var;
        String string;
        Bundle bundle;
        boolean z = b33.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        w23 w23Var = b33.a;
        if (i2 != -1) {
            qw4 pw4Var = new pw4(ike.a(i2), (byte) 2);
            if (i2 == 0) {
                pw4Var = new nw4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!o33.a(cancellationSignal)) {
                executor.execute(new k33(s23Var, pw4Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!o33.a(cancellationSignal)) {
                executor.execute(new u13(s23Var, (byte) 10));
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            qw4 qw4Var = null;
            if (i3 >= 34) {
                tw4Var = u4.d(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    tw4Var = null;
                } else {
                    tw4Var = new tw4(xje.a(string, bundle));
                }
            }
            if (tw4Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!o33.a(cancellationSignal)) {
                    executor.execute(new c39(s23Var, tw4Var, (byte) 22));
                    return;
                }
                return;
            }
            if (i3 >= 34) {
                qw4Var = u4.c(intent);
            } else {
                int i4 = qw4.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        qw4Var = x8e.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        wd6.i("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (o33.a(cancellationSignal)) {
                return;
            }
            executor.execute(new k33(s23Var, qw4Var, (byte) 1));
        }
    }
}

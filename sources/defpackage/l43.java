package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
public final class l43 extends n43 {
    public final Context e;
    public d43 f;
    public Executor g;
    public CancellationSignal h;
    public final m33 i;

    public l43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new m33(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.u05 d(defpackage.hua r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l43.d(hua):u05");
    }

    public final d43 e() {
        d43 d43Var = this.f;
        if (d43Var != null) {
            return d43Var;
        }
        vy5.f("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        vy5.f("executor");
        throw null;
    }

    public final void g(t05 t05Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var) {
        boolean z;
        t05Var.getClass();
        d43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = d43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (b53.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        gj0 gj0Var = new gj0(false);
        dj0 dj0Var = new dj0(false, null, null, true, null, null, false);
        fj0 fj0Var = new fj0(false, null, null);
        ej0 ej0Var = new ej0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        fj0 fj0Var2 = fj0Var;
        ej0 ej0Var2 = ej0Var;
        boolean z2 = false;
        for (g43 g43Var : t05Var.a) {
            if ((g43Var instanceof y05) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = c89.a;
                    ej0Var2 = new ej0(((y05) g43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = c89.a;
                    JSONObject jSONObject = new JSONObject(((y05) g43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        fj0Var2 = new fj0(true, lzh.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = t05Var.b;
        } else {
            z = false;
        }
        w9g a = qrh.a(context);
        new dj0(false, null, null, true, null, null, false);
        hj0 hj0Var = new hj0(gj0Var, dj0Var, a.l, false, 0, fj0Var2, ej0Var2, z);
        the b = uhe.b();
        b.c = new tc4[]{new tc4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new ovf(a, hj0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new ao2(new j43(cancellationSignal, this, (byte) 0), (byte) 9)).addOnFailureListener(new f92(this, cancellationSignal, (byte) 13));
    }
}

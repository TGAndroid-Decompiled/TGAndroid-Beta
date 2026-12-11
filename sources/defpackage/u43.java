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
public final class u43 extends w43 {
    public final Context e;
    public n43 f;
    public Executor g;
    public CancellationSignal h;
    public final w33 i;

    public u43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new w33(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.bz4 d(defpackage.xsa r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u43.d(xsa):bz4");
    }

    public final n43 e() {
        n43 n43Var = this.f;
        if (n43Var != null) {
            return n43Var;
        }
        fx5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        fx5.e("executor");
        throw null;
    }

    public final void g(az4 az4Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var) {
        boolean z;
        az4Var.getClass();
        n43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = n43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (k53.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        qi0 qi0Var = new qi0(false);
        ni0 ni0Var = new ni0(false, null, null, true, null, null, false);
        pi0 pi0Var = new pi0(false, null, null);
        oi0 oi0Var = new oi0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        pi0 pi0Var2 = pi0Var;
        oi0 oi0Var2 = oi0Var;
        boolean z2 = false;
        for (p43 p43Var : az4Var.a) {
            if ((p43Var instanceof fz4) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = v59.a;
                    oi0Var2 = new oi0(((fz4) p43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = v59.a;
                    JSONObject jSONObject = new JSONObject(((fz4) p43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        pi0Var2 = new pi0(true, b6f.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = az4Var.b;
        } else {
            z = false;
        }
        fhd a = qye.a(context);
        new ni0(false, null, null, true, null, null, false);
        ri0 ri0Var = new ri0(qi0Var, ni0Var, a.l, false, 0, pi0Var2, oi0Var2, z);
        esb b = fsb.b();
        b.c = new hb4[]{new hb4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new r6d(a, ri0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new lv2(new s43(cancellationSignal, this, (byte) 0), (byte) 8)).addOnFailureListener(new l92(this, cancellationSignal, (byte) 13));
    }
}

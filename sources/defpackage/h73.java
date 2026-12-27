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
public final class h73 extends j73 {
    public final Context e;
    public a73 f;
    public Executor g;
    public CancellationSignal h;
    public final i63 i;

    public h73(Context context) {
        context.getClass();
        this.e = context;
        this.i = new i63(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.u45 d(defpackage.m3b r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h73.d(m3b):u45");
    }

    public final a73 e() {
        a73 a73Var = this.f;
        if (a73Var != null) {
            return a73Var;
        }
        i46.f("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        i46.f("executor");
        throw null;
    }

    public final void g(t45 t45Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var) {
        boolean z;
        t45Var.getClass();
        a73Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = a73Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (w73.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        zj0 zj0Var = new zj0(false);
        wj0 wj0Var = new wj0(false, null, null, true, null, null, false);
        yj0 yj0Var = new yj0(false, null, null);
        xj0 xj0Var = new xj0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        yj0 yj0Var2 = yj0Var;
        xj0 xj0Var2 = xj0Var;
        boolean z2 = false;
        for (c73 c73Var : t45Var.a) {
            if ((c73Var instanceof y45) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = jf9.a;
                    xj0Var2 = new xj0(((y45) c73Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = jf9.a;
                    JSONObject jSONObject = new JSONObject(((y45) c73Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        yj0Var2 = new yj0(true, d5h.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = t45Var.b;
        } else {
            z = false;
        }
        uff a = hxg.a(context);
        new wj0(false, null, null, true, null, null, false);
        ak0 ak0Var = new ak0(zj0Var, wj0Var, a.l, false, 0, yj0Var2, xj0Var2, z);
        knd b = lnd.b();
        b.c = new ig4[]{new ig4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new g9a(a, ak0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new oq2(new f73(cancellationSignal, this, (byte) 0), (byte) 9)).addOnFailureListener(new eb2(this, cancellationSignal, (byte) 13));
    }
}

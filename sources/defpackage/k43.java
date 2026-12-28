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
public final class k43 extends m43 {
    public final Context e;
    public c43 f;
    public Executor g;
    public CancellationSignal h;
    public final l33 i;

    public k43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new l33(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.t05 d(defpackage.osa r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k43.d(osa):t05");
    }

    public final c43 e() {
        c43 c43Var = this.f;
        if (c43Var != null) {
            return c43Var;
        }
        uy5.f("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        uy5.f("executor");
        throw null;
    }

    public final void g(s05 s05Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var) {
        boolean z;
        s05Var.getClass();
        c43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = c43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (a53.a(cancellationSignal)) {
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
        for (f43 f43Var : s05Var.a) {
            if ((f43Var instanceof x05) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = j69.a;
                    ej0Var2 = new ej0(((x05) f43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = j69.a;
                    JSONObject jSONObject = new JSONObject(((x05) f43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        fj0Var2 = new fj0(true, tvh.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = s05Var.b;
        } else {
            z = false;
        }
        c6g a = boh.a(context);
        new dj0(false, null, null, true, null, null, false);
        hj0 hj0Var = new hj0(gj0Var, dj0Var, a.l, false, 0, fj0Var2, ej0Var2, z);
        xee b = yee.b();
        b.c = new sc4[]{new sc4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new vrf(a, hj0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new zn2(new i43(cancellationSignal, this, (byte) 0), (byte) 9)).addOnFailureListener(new e92(this, cancellationSignal, (byte) 13));
    }
}

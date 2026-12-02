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
public final class m43 extends o43 {
    public final Context e;
    public e43 f;
    public Executor g;
    public CancellationSignal h;
    public final n33 i;

    public m43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new n33(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.ky4 d(defpackage.pqa r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m43.d(pqa):ky4");
    }

    public final e43 e() {
        e43 e43Var = this.f;
        if (e43Var != null) {
            return e43Var;
        }
        pv5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        pv5.e("executor");
        throw null;
    }

    public final void g(jy4 jy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var) {
        boolean z;
        jy4Var.getClass();
        e43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = e43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        ei0 ei0Var = new ei0(false);
        bi0 bi0Var = new bi0(false, null, null, true, null, null, false);
        di0 di0Var = new di0(false, null, null);
        ci0 ci0Var = new ci0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        di0 di0Var2 = di0Var;
        ci0 ci0Var2 = ci0Var;
        boolean z2 = false;
        for (h43 h43Var : jy4Var.a) {
            if ((h43Var instanceof oy4) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = f39.a;
                    ci0Var2 = new ci0(((oy4) h43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = f39.a;
                    JSONObject jSONObject = new JSONObject(((oy4) h43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        di0Var2 = new di0(true, s3f.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = jy4Var.b;
        } else {
            z = false;
        }
        afd a = kwe.a(context);
        new bi0(false, null, null, true, null, null, false);
        fi0 fi0Var = new fi0(ei0Var, bi0Var, a.l, false, 0, di0Var2, ci0Var2, z);
        tpb b = upb.b();
        b.c = new bb4[]{new bb4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new gw8(a, fi0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new dv2(new k43(cancellationSignal, this, (byte) 0), (byte) 8)).addOnFailureListener(new e92(this, cancellationSignal, (byte) 13));
    }
}

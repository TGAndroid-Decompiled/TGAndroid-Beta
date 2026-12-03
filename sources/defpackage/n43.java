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
public final class n43 extends p43 {
    public final Context e;
    public f43 f;
    public Executor g;
    public CancellationSignal h;
    public final o33 i;

    public n43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new o33(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.ly4 d(defpackage.pqa r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n43.d(pqa):ly4");
    }

    public final f43 e() {
        f43 f43Var = this.f;
        if (f43Var != null) {
            return f43Var;
        }
        qv5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        qv5.e("executor");
        throw null;
    }

    public final void g(ky4 ky4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        boolean z;
        ky4Var.getClass();
        f43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = f43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (d53.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        fi0 fi0Var = new fi0(false);
        ci0 ci0Var = new ci0(false, null, null, true, null, null, false);
        ei0 ei0Var = new ei0(false, null, null);
        di0 di0Var = new di0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        ei0 ei0Var2 = ei0Var;
        di0 di0Var2 = di0Var;
        boolean z2 = false;
        for (i43 i43Var : ky4Var.a) {
            if ((i43Var instanceof py4) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = f39.a;
                    di0Var2 = new di0(((py4) i43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = f39.a;
                    JSONObject jSONObject = new JSONObject(((py4) i43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        ei0Var2 = new ei0(true, r3f.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = ky4Var.b;
        } else {
            z = false;
        }
        zed a = jwe.a(context);
        new ci0(false, null, null, true, null, null, false);
        gi0 gi0Var = new gi0(fi0Var, ci0Var, a.l, false, 0, ei0Var2, di0Var2, z);
        tpb b = upb.b();
        b.c = new bb4[]{new bb4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new gw8(a, gi0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new ev2(new l43(cancellationSignal, this, (byte) 0), (byte) 8)).addOnFailureListener(new f92(this, cancellationSignal, (byte) 13));
    }
}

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
public final class m63 extends o63 {
    public final Context e;
    public e63 f;
    public Executor g;
    public CancellationSignal h;
    public final n53 i;

    public m63(Context context) {
        context.getClass();
        this.e = context;
        this.i = new n53(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.v35 d(defpackage.g2b r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m63.d(g2b):v35");
    }

    public final e63 e() {
        e63 e63Var = this.f;
        if (e63Var != null) {
            return e63Var;
        }
        j36.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        j36.e("executor");
        throw null;
    }

    public final void g(u35 u35Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var) {
        boolean z;
        u35Var.getClass();
        e63Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = e63Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (b73.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        cj0 cj0Var = new cj0(false);
        zi0 zi0Var = new zi0(false, null, null, true, null, null, false);
        bj0 bj0Var = new bj0(false, null, null);
        aj0 aj0Var = new aj0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        bj0 bj0Var2 = bj0Var;
        aj0 aj0Var2 = aj0Var;
        boolean z2 = false;
        for (h63 h63Var : u35Var.a) {
            if ((h63Var instanceof z35) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = ud9.a;
                    aj0Var2 = new aj0(((z35) h63Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = ud9.a;
                    JSONObject jSONObject = new JSONObject(((z35) h63Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        bj0Var2 = new bj0(true, hjf.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = u35Var.b;
        } else {
            z = false;
        }
        aud a = nbf.a(context);
        new zi0(false, null, null, true, null, null, false);
        dj0 dj0Var = new dj0(cj0Var, zi0Var, a.l, false, 0, bj0Var2, aj0Var2, z);
        e2c b = f2c.b();
        b.c = new lf4[]{new lf4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new grd(a, dj0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new lz2(new k63(cancellationSignal, this, (byte) 0), (byte) 6)).addOnFailureListener(new oa2(this, cancellationSignal, (byte) 13));
    }
}

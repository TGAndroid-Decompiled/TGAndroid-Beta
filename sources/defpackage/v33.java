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
public final class v33 extends x33 {
    public final Context e;
    public o33 f;
    public Executor g;
    public CancellationSignal h;
    public final w23 i;

    public v33(Context context) {
        context.getClass();
        this.e = context;
        this.i = new w23(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.tw4 d(defpackage.tna r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v33.d(tna):tw4");
    }

    public final o33 e() {
        o33 o33Var = this.f;
        if (o33Var != null) {
            return o33Var;
        }
        pt5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        pt5.e("executor");
        throw null;
    }

    public final void g(sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var) {
        boolean z;
        sw4Var.getClass();
        o33Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = o33Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (k43.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        hi0 hi0Var = new hi0(false);
        ei0 ei0Var = new ei0(false, null, null, true, null, null, false);
        gi0 gi0Var = new gi0(false, null, null);
        fi0 fi0Var = new fi0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        gi0 gi0Var2 = gi0Var;
        fi0 fi0Var2 = fi0Var;
        boolean z2 = false;
        for (q33 q33Var : sw4Var.a) {
            if ((q33Var instanceof xw4) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = j09.a;
                    fi0Var2 = new fi0(((xw4) q33Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = j09.a;
                    JSONObject jSONObject = new JSONObject(((xw4) q33Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        gi0Var2 = new gi0(true, h0f.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = sw4Var.b;
        } else {
            z = false;
        }
        rbd a = yse.a(context);
        new ei0(false, null, null, true, null, null, false);
        ii0 ii0Var = new ii0(hi0Var, ei0Var, a.l, false, 0, gi0Var2, fi0Var2, z);
        xmb b = ymb.b();
        b.c = new da4[]{new da4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new ha9(a, ii0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new uh2(new t33(cancellationSignal, this, (byte) 0), (byte) 10)).addOnFailureListener(new t82(this, cancellationSignal, (byte) 13));
    }
}

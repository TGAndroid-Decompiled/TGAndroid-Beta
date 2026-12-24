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
public final class q73 extends s73 {
    public final Context e;
    public i73 f;
    public Executor g;
    public CancellationSignal h;
    public final q63 i;

    public q73(Context context) {
        context.getClass();
        this.e = context;
        this.i = new q63(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.z45 d(defpackage.u3b r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q73.d(u3b):z45");
    }

    public final i73 e() {
        i73 i73Var = this.f;
        if (i73Var != null) {
            return i73Var;
        }
        q46.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        q46.e("executor");
        throw null;
    }

    public final void g(y45 y45Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var) {
        boolean z;
        y45Var.getClass();
        i73Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = i73Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (f83.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        ck0 ck0Var = new ck0(false);
        zj0 zj0Var = new zj0(false, null, null, true, null, null, false);
        bk0 bk0Var = new bk0(false, null, null);
        ak0 ak0Var = new ak0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        bk0 bk0Var2 = bk0Var;
        ak0 ak0Var2 = ak0Var;
        boolean z2 = false;
        for (l73 l73Var : y45Var.a) {
            if ((l73Var instanceof d55) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = mf9.a;
                    ak0Var2 = new ak0(((d55) l73Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = mf9.a;
                    JSONObject jSONObject = new JSONObject(((d55) l73Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        bk0Var2 = new bk0(true, ulf.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = y45Var.b;
        } else {
            z = false;
        }
        nwd a = aef.a(context);
        new zj0(false, null, null, true, null, null, false);
        dk0 dk0Var = new dk0(ck0Var, zj0Var, a.l, false, 0, bk0Var2, ak0Var2, z);
        f4c b = g4c.b();
        b.c = new pg4[]{new pg4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new vld(a, dk0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new wq2(new o73(cancellationSignal, this, (byte) 0), (byte) 9)).addOnFailureListener(new lb2(this, cancellationSignal, (byte) 13));
    }
}

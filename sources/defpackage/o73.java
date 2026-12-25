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
public final class o73 extends q73 {
    public final Context e;
    public g73 f;
    public Executor g;
    public CancellationSignal h;
    public final o63 i;

    public o73(Context context) {
        context.getClass();
        this.e = context;
        this.i = new o63(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.x45 d(defpackage.u2b r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o73.d(u2b):x45");
    }

    public final g73 e() {
        g73 g73Var = this.f;
        if (g73Var != null) {
            return g73Var;
        }
        n46.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        n46.e("executor");
        throw null;
    }

    public final void g(w45 w45Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var) {
        boolean z;
        w45Var.getClass();
        g73Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = g73Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (d83.a(cancellationSignal)) {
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
        for (j73 j73Var : w45Var.a) {
            if ((j73Var instanceof b55) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = ne9.a;
                    ak0Var2 = new ak0(((b55) j73Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = ne9.a;
                    JSONObject jSONObject = new JSONObject(((b55) j73Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        bk0Var2 = new bk0(true, okf.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = w45Var.b;
        } else {
            z = false;
        }
        evd a = scf.a(context);
        new zj0(false, null, null, true, null, null, false);
        dk0 dk0Var = new dk0(ck0Var, zj0Var, a.l, false, 0, bk0Var2, ak0Var2, z);
        z2c b = a3c.b();
        b.c = new ng4[]{new ng4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new mkd(a, dk0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new uq2(new m73(cancellationSignal, this, (byte) 0), (byte) 9)).addOnFailureListener(new jb2(this, cancellationSignal, (byte) 13));
    }
}

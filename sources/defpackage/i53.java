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
public final class i53 extends k53 {
    public final Context e;
    public a53 f;
    public Executor g;
    public CancellationSignal h;
    public final j43 i;

    public i53(Context context) {
        context.getClass();
        this.e = context;
        this.i = new j43(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.uz4 d(defpackage.mua r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i53.d(mua):uz4");
    }

    public final a53 e() {
        a53 a53Var = this.f;
        if (a53Var != null) {
            return a53Var;
        }
        gy5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        gy5.e("executor");
        throw null;
    }

    public final void g(tz4 tz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var) {
        boolean z;
        tz4Var.getClass();
        a53Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = a53Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (y53.a(cancellationSignal)) {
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
        for (d53 d53Var : tz4Var.a) {
            if ((d53Var instanceof yz4) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = c79.a;
                    oi0Var2 = new oi0(((yz4) d53Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = c79.a;
                    JSONObject jSONObject = new JSONObject(((yz4) d53Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        pi0Var2 = new pi0(true, k8f.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = tz4Var.b;
        } else {
            z = false;
        }
        mjd a = a1f.a(context);
        new ni0(false, null, null, true, null, null, false);
        ri0 ri0Var = new ri0(qi0Var, ni0Var, a.l, false, 0, pi0Var2, oi0Var2, z);
        dub b = eub.b();
        b.c = new yb4[]{new yb4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new u89(a, ri0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new ow2(new g53(cancellationSignal, this, (byte) 0), (byte) 7)).addOnFailureListener(new l92(this, cancellationSignal, (byte) 13));
    }
}

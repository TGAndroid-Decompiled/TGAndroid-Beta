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
public final class e53 extends g53 {
    public final Context e;
    public w43 f;
    public Executor g;
    public CancellationSignal h;
    public final f43 i;

    public e53(Context context) {
        context.getClass();
        this.e = context;
        this.i = new f43(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.yz4 d(defpackage.dwa r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e53.d(dwa):yz4");
    }

    public final w43 e() {
        w43 w43Var = this.f;
        if (w43Var != null) {
            return w43Var;
        }
        ry5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        ry5.e("executor");
        throw null;
    }

    public final void g(xz4 xz4Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var) {
        boolean z;
        xz4Var.getClass();
        w43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = w43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (t53.a(cancellationSignal)) {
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
        for (z43 z43Var : xz4Var.a) {
            if ((z43Var instanceof c05) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = w89.a;
                    oi0Var2 = new oi0(((c05) z43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = w89.a;
                    JSONObject jSONObject = new JSONObject(((c05) z43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        pi0Var2 = new pi0(true, obf.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = xz4Var.b;
        } else {
            z = false;
        }
        umd a = e4f.a(context);
        new ni0(false, null, null, true, null, null, false);
        ri0 ri0Var = new ri0(qi0Var, ni0Var, a.l, false, 0, pi0Var2, oi0Var2, z);
        kwb b = lwb.b();
        b.c = new vb4[]{new vb4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new k59(a, ri0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new uv2(new c53(cancellationSignal, this, (byte) 0), (byte) 8)).addOnFailureListener(new g92(this, cancellationSignal, (byte) 13));
    }
}

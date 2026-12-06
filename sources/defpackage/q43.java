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
public final class q43 extends s43 {
    public final Context e;
    public j43 f;
    public Executor g;
    public CancellationSignal h;
    public final s33 i;

    public q43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new s33(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.zy4 d(defpackage.isa r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q43.d(isa):zy4");
    }

    public final j43 e() {
        j43 j43Var = this.f;
        if (j43Var != null) {
            return j43Var;
        }
        dw5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        dw5.e("executor");
        throw null;
    }

    public final void g(yy4 yy4Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var) {
        boolean z;
        yy4Var.getClass();
        j43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = j43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (g53.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        ki0 ki0Var = new ki0(false);
        hi0 hi0Var = new hi0(false, null, null, true, null, null, false);
        ji0 ji0Var = new ji0(false, null, null);
        ii0 ii0Var = new ii0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        ji0 ji0Var2 = ji0Var;
        ii0 ii0Var2 = ii0Var;
        boolean z2 = false;
        for (l43 l43Var : yy4Var.a) {
            if ((l43Var instanceof dz4) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = w49.a;
                    ii0Var2 = new ii0(((dz4) l43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = w49.a;
                    JSONObject jSONObject = new JSONObject(((dz4) l43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        ji0Var2 = new ji0(true, o5f.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = yy4Var.b;
        } else {
            z = false;
        }
        ugd a = eye.a(context);
        new hi0(false, null, null, true, null, null, false);
        li0 li0Var = new li0(ki0Var, hi0Var, a.l, false, 0, ji0Var2, ii0Var2, z);
        nrb b = orb.b();
        b.c = new eb4[]{new eb4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new n59(a, li0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new yv2(new o43(cancellationSignal, this, (byte) 0), (byte) 7)).addOnFailureListener(new j92(this, cancellationSignal, (byte) 13));
    }
}

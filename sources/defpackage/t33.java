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
public final class t33 extends v33 {
    public final Context e;
    public l33 f;
    public Executor g;
    public CancellationSignal h;
    public final u23 i;

    public t33(Context context) {
        context.getClass();
        this.e = context;
        this.i = new u23(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.px4 d(defpackage.zpa r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t33.d(zpa):px4");
    }

    public final l33 e() {
        l33 l33Var = this.f;
        if (l33Var != null) {
            return l33Var;
        }
        uu5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        uu5.e("executor");
        throw null;
    }

    public final void g(ox4 ox4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var) {
        boolean z;
        ox4Var.getClass();
        l33Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = l33Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (j43.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        rh0 rh0Var = new rh0(false);
        oh0 oh0Var = new oh0(false, null, null, true, null, null, false);
        qh0 qh0Var = new qh0(false, null, null);
        ph0 ph0Var = new ph0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        qh0 qh0Var2 = qh0Var;
        ph0 ph0Var2 = ph0Var;
        boolean z2 = false;
        for (o33 o33Var : ox4Var.a) {
            if ((o33Var instanceof tx4) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = o29.a;
                    ph0Var2 = new ph0(((tx4) o33Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = o29.a;
                    JSONObject jSONObject = new JSONObject(((tx4) o33Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        qh0Var2 = new qh0(true, u2f.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = ox4Var.b;
        } else {
            z = false;
        }
        aed a = mve.a(context);
        new oh0(false, null, null, true, null, null, false);
        sh0 sh0Var = new sh0(rh0Var, oh0Var, a.l, false, 0, qh0Var2, ph0Var2, z);
        apb b = bpb.b();
        b.c = new ga4[]{new ga4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new bc9(a, sh0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new ku2(new r33(cancellationSignal, this, (byte) 0), (byte) 8)).addOnFailureListener(new r82(this, cancellationSignal, (byte) 13));
    }
}

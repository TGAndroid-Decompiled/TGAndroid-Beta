package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Arrays;
public final class oc4 extends x25 implements aa9 {
    public static final yn l = new yn("Fido.FIDO2_API", new su5((byte) 22), new Object());
    public static final yn m = new yn("IdentityCredentials.API", new su5((byte) 0), new Object());
    public static final yn n = new yn("ClientNotification.API", new su5((byte) 5), new Object());
    public static final yn o = new yn("ClientTelemetry.API", new su5((byte) 6), new Object());
    public static final yn p = new yn("ModuleInstall.API", new su5((byte) 4), new Object());
    public static final yn q = new yn("SmsRetriever.API", new su5((byte) 11), new Object());
    public static final yn r = new yn("LocationServices.API", new su5((byte) 14), new Object());
    public static final yn s = new yn("RecaptchaBase.API", new su5((byte) 19), new Object());
    public static final yn t = new yn("CloudMessaging.API", new su5((byte) 17), new Object());
    public static final yn u = new yn("CastApi.API", new su5((byte) 20), new Object());
    public static byte v = 1;

    public oc4(Context context, w25 w25Var) {
        super(context, e2d.a, d2d.a, w25Var);
    }

    public final Task f(fy7... fy7VarArr) {
        boolean z;
        if (fy7VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        w1f.a("Please provide at least one OptionalModuleApi.", z);
        for (fy7 fy7Var : fy7VarArr) {
            w1f.i(fy7Var, "Requested API must not be null.");
        }
        eo b = eo.b(Arrays.asList(fy7VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new hk7(0, true));
        }
        zob b2 = apb.b();
        b2.c = new ha4[]{lod.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new pob(this, b, false, (byte) 8);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        zob b = apb.b();
        b.c = new ha4[]{apd.a};
        b.a = new nsd(getCredentialRequest, (byte) 6);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Intent h() {
        int l2 = l();
        int i = l2 - 1;
        if (l2 != 0) {
            vn vnVar = this.e;
            Context context = this.a;
            if (i != 2) {
                if (i != 3) {
                    qed.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = qed.a(context, (GoogleSignInOptions) vnVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return qed.a(context, (GoogleSignInOptions) vnVar);
            }
            qed.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = qed.a(context, (GoogleSignInOptions) vnVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(lpb lpbVar) {
        zob b = apb.b();
        b.c = new ha4[]{kod.a};
        b.b = false;
        b.a = new ic9(lpbVar, (byte) 24);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, h35 h35Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            w1f.i(looper, "invalid null looper");
        }
        eb6 z = fo3.z(looper, h35Var, h35.class.getSimpleName());
        px pxVar = new px(this, z);
        pob pobVar = new pob(pxVar, locationRequest, false, (byte) 12);
        ?? obj = new Object();
        obj.e = true;
        obj.a = pobVar;
        obj.b = pxVar;
        obj.c = z;
        obj.f = (short) 2436;
        b(obj.a());
    }

    public final Task k() {
        boolean z;
        BasePendingResult basePendingResult;
        if (l() == 3) {
            z = true;
        } else {
            z = false;
        }
        qed.a.a("Signing out", new Object[0]);
        qed.b(this.a);
        gcd gcdVar = this.i;
        if (z) {
            BasePendingResult d7bVar = new d7b(gcdVar, (byte) 0);
            d7bVar.a(Status.e);
            basePendingResult = d7bVar;
        } else {
            oed oedVar = new oed(gcdVar, (byte) 0);
            gcdVar.b.d(1, oedVar);
            basePendingResult = oedVar;
        }
        return lmd.a(basePendingResult, new lof((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            y25 y25Var = y25.e;
            int c = y25Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (y25Var.a(c, context, null) == null && eu3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
                b = 3;
                v = (byte) 3;
            } else {
                b = 2;
                v = (byte) 2;
            }
        }
        return b;
    }

    public final Task m(String[] strArr) {
        zob b = apb.b();
        b.a = new nsd(this, strArr);
        b.c = new ha4[]{vod.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

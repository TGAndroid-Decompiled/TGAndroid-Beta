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
public final class mb4 extends e15 implements s79 {
    public static final yn l = new yn("Fido.FIDO2_API", new rs5((byte) 22), new Object());
    public static final yn m = new yn("IdentityCredentials.API", new rs5((byte) 0), new Object());
    public static final yn n = new yn("ClientNotification.API", new rs5((byte) 5), new Object());
    public static final yn o = new yn("ClientTelemetry.API", new rs5((byte) 6), new Object());
    public static final yn p = new yn("ModuleInstall.API", new rs5((byte) 4), new Object());
    public static final yn q = new yn("SmsRetriever.API", new rs5((byte) 11), new Object());
    public static final yn r = new yn("LocationServices.API", new rs5((byte) 14), new Object());
    public static final yn s = new yn("RecaptchaBase.API", new rs5((byte) 19), new Object());
    public static final yn t = new yn("CloudMessaging.API", new rs5((byte) 17), new Object());
    public static final yn u = new yn("CastApi.API", new rs5((byte) 20), new Object());
    public static byte v = 1;

    public mb4(Context context, d15 d15Var) {
        super(context, lzc.a, kzc.a, d15Var);
    }

    public final Task f(uv7... uv7VarArr) {
        boolean z;
        if (uv7VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        vye.a("Please provide at least one OptionalModuleApi.", z);
        for (uv7 uv7Var : uv7VarArr) {
            vye.i(uv7Var, "Requested API must not be null.");
        }
        eo b = eo.b(Arrays.asList(uv7VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new di7(0, true));
        }
        lmb b2 = mmb.b();
        b2.c = new j94[]{kld.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new qkc(this, b, false, (byte) 6);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        lmb b = mmb.b();
        b.c = new j94[]{zld.a};
        b.a = new rde(getCredentialRequest, (byte) 3);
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
                    vbd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = vbd.a(context, (GoogleSignInOptions) vnVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return vbd.a(context, (GoogleSignInOptions) vnVar);
            }
            vbd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = vbd.a(context, (GoogleSignInOptions) vnVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(xmb xmbVar) {
        lmb b = mmb.b();
        b.c = new j94[]{jld.a};
        b.b = false;
        b.a = new gh9(xmbVar, (byte) 22);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, o15 o15Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            vye.i(looper, "invalid null looper");
        }
        d96 T = jj3.T(looper, o15Var, o15.class.getSimpleName());
        qx qxVar = new qx(this, T);
        qkc qkcVar = new qkc(qxVar, locationRequest, false, (byte) 10);
        ?? obj = new Object();
        obj.e = true;
        obj.a = qkcVar;
        obj.b = qxVar;
        obj.c = T;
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
        vbd.a.a("Signing out", new Object[0]);
        vbd.b(this.a);
        l9d l9dVar = this.i;
        if (z) {
            BasePendingResult s4bVar = new s4b(l9dVar, (byte) 0);
            s4bVar.a(Status.e);
            basePendingResult = s4bVar;
        } else {
            tbd tbdVar = new tbd(l9dVar, (byte) 0);
            l9dVar.b.d(1, tbdVar);
            basePendingResult = tbdVar;
        }
        return mjd.a(basePendingResult, new rlf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            f15 f15Var = f15.e;
            int c = f15Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (f15Var.a(c, context, null) == null && ft3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        lmb b = mmb.b();
        b.a = new rde(this, strArr);
        b.c = new j94[]{wld.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

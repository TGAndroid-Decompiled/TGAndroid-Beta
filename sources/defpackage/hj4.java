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
public final class hj4 extends bc5 implements dn9 {
    public static final bq l = new bq("Fido.FIDO2_API", new n46((byte) 22), new Object());
    public static final bq m = new bq("IdentityCredentials.API", new n46((byte) 0), new Object());
    public static final bq n = new bq("ClientNotification.API", new n46((byte) 5), new Object());
    public static final bq o = new bq("ClientTelemetry.API", new n46((byte) 6), new Object());
    public static final bq p = new bq("ModuleInstall.API", new n46((byte) 4), new Object());
    public static final bq q = new bq("SmsRetriever.API", new n46((byte) 11), new Object());
    public static final bq r = new bq("LocationServices.API", new n46((byte) 14), new Object());
    public static final bq s = new bq("RecaptchaBase.API", new n46((byte) 19), new Object());
    public static final bq t = new bq("CloudMessaging.API", new n46((byte) 17), new Object());
    public static final bq u = new bq("CastApi.API", new n46((byte) 20), new Object());
    public static byte v = 1;

    public hj4(Context context, ac5 ac5Var) {
        super(context, okd.a, nkd.a, ac5Var);
    }

    public final Task f(oa8... oa8VarArr) {
        boolean z;
        if (oa8VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        zkf.a("Please provide at least one OptionalModuleApi.", z);
        for (oa8 oa8Var : oa8VarArr) {
            zkf.i(oa8Var, "Requested API must not be null.");
        }
        gq b = gq.b(Arrays.asList(oa8VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new qu7(0, true));
        }
        f4c b2 = g4c.b();
        b2.c = new pg4[]{v6e.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new s8b(this, b, (byte) 13);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        f4c b = g4c.b();
        b.c = new pg4[]{n7e.a};
        b.a = new jxd(getCredentialRequest, (byte) 9);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Intent h() {
        int l2 = l();
        int i = l2 - 1;
        if (l2 != 0) {
            yp ypVar = this.e;
            Context context = this.a;
            if (i != 2) {
                if (i != 3) {
                    exd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = exd.a(context, (GoogleSignInOptions) ypVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return exd.a(context, (GoogleSignInOptions) ypVar);
            }
            exd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = exd.a(context, (GoogleSignInOptions) ypVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(q4c q4cVar) {
        f4c b = g4c.b();
        b.c = new pg4[]{s6e.a};
        b.b = false;
        b.a = new tld(q4cVar, (byte) 2);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, lc5 lc5Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            zkf.i(looper, "invalid null looper");
        }
        gl6 m2 = oo4.m(looper, lc5Var, lc5.class.getSimpleName());
        tz tzVar = new tz(this, m2);
        s8b s8bVar = new s8b(tzVar, locationRequest, (byte) 17);
        ?? obj = new Object();
        obj.e = true;
        obj.a = s8bVar;
        obj.b = tzVar;
        obj.c = m2;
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
        exd.a.a("Signing out", new Object[0]);
        exd.b(this.a);
        rud rudVar = this.i;
        if (z) {
            BasePendingResult ulbVar = new ulb(rudVar, (byte) 0);
            ulbVar.a(Status.e);
            basePendingResult = ulbVar;
        } else {
            cxd cxdVar = new cxd(rudVar, (byte) 0);
            rudVar.b.d(1, cxdVar);
            basePendingResult = cxdVar;
        }
        return u4e.a(basePendingResult, new Object());
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            cc5 cc5Var = cc5.e;
            int c = cc5Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (cc5Var.a(c, context, null) == null && rz3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        f4c b = g4c.b();
        b.a = new jxd(this, strArr);
        b.c = new pg4[]{g7e.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

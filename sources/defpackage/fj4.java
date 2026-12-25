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
public final class fj4 extends yb5 implements dm9 {
    public static final bq l = new bq("Fido.FIDO2_API", new k46((byte) 22), new Object());
    public static final bq m = new bq("IdentityCredentials.API", new k46((byte) 0), new Object());
    public static final bq n = new bq("ClientNotification.API", new k46((byte) 5), new Object());
    public static final bq o = new bq("ClientTelemetry.API", new k46((byte) 6), new Object());
    public static final bq p = new bq("ModuleInstall.API", new k46((byte) 4), new Object());
    public static final bq q = new bq("SmsRetriever.API", new k46((byte) 11), new Object());
    public static final bq r = new bq("LocationServices.API", new k46((byte) 14), new Object());
    public static final bq s = new bq("RecaptchaBase.API", new k46((byte) 19), new Object());
    public static final bq t = new bq("CloudMessaging.API", new k46((byte) 17), new Object());
    public static final bq u = new bq("CastApi.API", new k46((byte) 20), new Object());
    public static byte v = 1;

    public fj4(Context context, xb5 xb5Var) {
        super(context, fjd.a, ejd.a, xb5Var);
    }

    public final Task f(r98... r98VarArr) {
        boolean z;
        if (r98VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        rjf.a("Please provide at least one OptionalModuleApi.", z);
        for (r98 r98Var : r98VarArr) {
            rjf.i(r98Var, "Requested API must not be null.");
        }
        gq b = gq.b(Arrays.asList(r98VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new cu7(0, true));
        }
        z2c b2 = a3c.b();
        b2.c = new ng4[]{n5e.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new t7b(this, b, (byte) 13);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        z2c b = a3c.b();
        b.c = new ng4[]{f6e.a};
        b.a = new awd(getCredentialRequest, (byte) 9);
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
                    vvd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = vvd.a(context, (GoogleSignInOptions) ypVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return vvd.a(context, (GoogleSignInOptions) ypVar);
            }
            vvd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = vvd.a(context, (GoogleSignInOptions) ypVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(k3c k3cVar) {
        z2c b = a3c.b();
        b.c = new ng4[]{m5e.a};
        b.b = false;
        b.a = new kkd(k3cVar, (byte) 2);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, ic5 ic5Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            rjf.i(looper, "invalid null looper");
        }
        el6 m2 = mo4.m(looper, ic5Var, ic5.class.getSimpleName());
        tz tzVar = new tz(this, m2);
        t7b t7bVar = new t7b(tzVar, locationRequest, (byte) 17);
        ?? obj = new Object();
        obj.e = true;
        obj.a = t7bVar;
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
        vvd.a.a("Signing out", new Object[0]);
        vvd.b(this.a);
        itd itdVar = this.i;
        if (z) {
            BasePendingResult vkbVar = new vkb(itdVar, (byte) 0);
            vkbVar.a(Status.e);
            basePendingResult = vkbVar;
        } else {
            tvd tvdVar = new tvd(itdVar, (byte) 0);
            itdVar.b.d(1, tvdVar);
            basePendingResult = tvdVar;
        }
        return q3e.a(basePendingResult, new Object());
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            zb5 zb5Var = zb5.e;
            int c = zb5Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (zb5Var.a(c, context, null) == null && pz3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        z2c b = a3c.b();
        b.a = new awd(this, strArr);
        b.c = new ng4[]{y5e.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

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
public final class pe4 extends c65 implements le9 {
    public static final ap l = new ap("Fido.FIDO2_API", new ay5((byte) 22), new Object());
    public static final ap m = new ap("IdentityCredentials.API", new ay5((byte) 0), new Object());
    public static final ap n = new ap("ClientNotification.API", new ay5((byte) 5), new Object());
    public static final ap o = new ap("ClientTelemetry.API", new ay5((byte) 6), new Object());
    public static final ap p = new ap("ModuleInstall.API", new ay5((byte) 4), new Object());
    public static final ap q = new ap("SmsRetriever.API", new ay5((byte) 11), new Object());
    public static final ap r = new ap("LocationServices.API", new ay5((byte) 14), new Object());
    public static final ap s = new ap("RecaptchaBase.API", new ay5((byte) 19), new Object());
    public static final ap t = new ap("CloudMessaging.API", new ay5((byte) 17), new Object());
    public static final ap u = new ap("CastApi.API", new ay5((byte) 20), new Object());
    public static byte v = 1;

    public pe4(Context context, b65 b65Var) {
        super(context, p7d.a, o7d.a, b65Var);
    }

    public final Task f(l28... l28VarArr) {
        boolean z;
        if (l28VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        j7f.a("Please provide at least one OptionalModuleApi.", z);
        for (l28 l28Var : l28VarArr) {
            j7f.i(l28Var, "Requested API must not be null.");
        }
        fp b = fp.b(Arrays.asList(l28VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new kn7(0, true));
        }
        xtb b2 = ytb.b();
        b2.c = new xb4[]{ttd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new qgc(this, b, false, (byte) 9);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        xtb b = ytb.b();
        b.c = new xb4[]{iud.a};
        b.a = new ajd(getCredentialRequest, (byte) 10);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Intent h() {
        int l2 = l();
        int i = l2 - 1;
        if (l2 != 0) {
            xo xoVar = this.e;
            Context context = this.a;
            if (i != 2) {
                if (i != 3) {
                    zjd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = zjd.a(context, (GoogleSignInOptions) xoVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return zjd.a(context, (GoogleSignInOptions) xoVar);
            }
            zjd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = zjd.a(context, (GoogleSignInOptions) xoVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(mub mubVar) {
        xtb b = ytb.b();
        b.c = new xb4[]{std.a};
        b.b = false;
        b.a = new zz8(mubVar, (byte) 25);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, m65 m65Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            j7f.i(looper, "invalid null looper");
        }
        qe6 j0 = v64.j0(looper, m65Var, m65.class.getSimpleName());
        oy oyVar = new oy(this, j0);
        qgc qgcVar = new qgc(oyVar, locationRequest, false, (byte) 12);
        ?? obj = new Object();
        obj.e = true;
        obj.a = qgcVar;
        obj.b = oyVar;
        obj.c = j0;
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
        zjd.a.a("Signing out", new Object[0]);
        zjd.b(this.a);
        nhd nhdVar = this.i;
        if (z) {
            BasePendingResult acbVar = new acb(nhdVar, (byte) 0);
            acbVar.a(Status.e);
            basePendingResult = acbVar;
        } else {
            xjd xjdVar = new xjd(nhdVar, (byte) 0);
            nhdVar.b.d(1, xjdVar);
            basePendingResult = xjdVar;
        }
        return urd.a(basePendingResult, new utf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            d65 d65Var = d65.e;
            int c = d65Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (d65Var.a(c, context, null) == null && vv3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        xtb b = ytb.b();
        b.a = new ajd(this, strArr);
        b.c = new xb4[]{dud.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

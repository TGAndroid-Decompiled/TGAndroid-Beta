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
public final class ne4 extends n65 implements jg9 {
    public static final ap l = new ap("Fido.FIDO2_API", new oy5((byte) 22), new Object());
    public static final ap m = new ap("IdentityCredentials.API", new oy5((byte) 0), new Object());
    public static final ap n = new ap("ClientNotification.API", new oy5((byte) 5), new Object());
    public static final ap o = new ap("ClientTelemetry.API", new oy5((byte) 6), new Object());
    public static final ap p = new ap("ModuleInstall.API", new oy5((byte) 4), new Object());
    public static final ap q = new ap("SmsRetriever.API", new oy5((byte) 11), new Object());
    public static final ap r = new ap("LocationServices.API", new oy5((byte) 14), new Object());
    public static final ap s = new ap("RecaptchaBase.API", new oy5((byte) 19), new Object());
    public static final ap t = new ap("CloudMessaging.API", new oy5((byte) 17), new Object());
    public static final ap u = new ap("CastApi.API", new oy5((byte) 20), new Object());
    public static byte v = 1;

    public ne4(Context context, m65 m65Var) {
        super(context, abd.a, zad.a, m65Var);
    }

    public final Task f(b48... b48VarArr) {
        boolean z;
        if (b48VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        saf.a("Please provide at least one OptionalModuleApi.", z);
        for (b48 b48Var : b48VarArr) {
            saf.i(b48Var, "Requested API must not be null.");
        }
        fp b = fp.b(Arrays.asList(b48VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new po7(0, true));
        }
        kwb b2 = lwb.b();
        b2.c = new vb4[]{fxd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new zob(this, b, false, (byte) 11);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        kwb b = lwb.b();
        b.c = new vb4[]{uxd.a};
        b.a = new rdd(getCredentialRequest, (byte) 13);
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
                    lnd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = lnd.a(context, (GoogleSignInOptions) xoVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return lnd.a(context, (GoogleSignInOptions) xoVar);
            }
            lnd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = lnd.a(context, (GoogleSignInOptions) xoVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(wwb wwbVar) {
        kwb b = lwb.b();
        b.c = new vb4[]{bxd.a};
        b.b = false;
        b.a = new oq9(wwbVar, (byte) 17);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, x65 x65Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            saf.i(looper, "invalid null looper");
        }
        ff6 B0 = zd3.B0(looper, x65Var, x65.class.getSimpleName());
        oy oyVar = new oy(this, B0);
        zob zobVar = new zob(oyVar, locationRequest, false, (byte) 14);
        ?? obj = new Object();
        obj.e = true;
        obj.a = zobVar;
        obj.b = oyVar;
        obj.c = B0;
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
        lnd.a.a("Signing out", new Object[0]);
        lnd.b(this.a);
        bld bldVar = this.i;
        if (z) {
            BasePendingResult xdbVar = new xdb(bldVar, (byte) 0);
            xdbVar.a(Status.e);
            basePendingResult = xdbVar;
        } else {
            jnd jndVar = new jnd(bldVar, (byte) 0);
            bldVar.b.d(1, jndVar);
            basePendingResult = jndVar;
        }
        return dvd.a(basePendingResult, new gxf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            o65 o65Var = o65.e;
            int c = o65Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (o65Var.a(c, context, null) == null && xv3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        kwb b = lwb.b();
        b.a = new rdd(this, strArr);
        b.c = new vb4[]{pxd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

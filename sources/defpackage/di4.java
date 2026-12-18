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
public final class di4 extends ta5 implements jl9 {
    public static final bp l = new bp("Fido.FIDO2_API", new g36((byte) 22), new Object());
    public static final bp m = new bp("IdentityCredentials.API", new g36((byte) 0), new Object());
    public static final bp n = new bp("ClientNotification.API", new g36((byte) 5), new Object());
    public static final bp o = new bp("ClientTelemetry.API", new g36((byte) 6), new Object());
    public static final bp p = new bp("ModuleInstall.API", new g36((byte) 4), new Object());
    public static final bp q = new bp("SmsRetriever.API", new g36((byte) 11), new Object());
    public static final bp r = new bp("LocationServices.API", new g36((byte) 14), new Object());
    public static final bp s = new bp("RecaptchaBase.API", new g36((byte) 19), new Object());
    public static final bp t = new bp("CloudMessaging.API", new g36((byte) 17), new Object());
    public static final bp u = new bp("CastApi.API", new g36((byte) 20), new Object());
    public static byte v = 1;

    public di4(Context context, sa5 sa5Var) {
        super(context, aid.a, zhd.a, sa5Var);
    }

    public final Task f(z88... z88VarArr) {
        boolean z;
        if (z88VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        mif.a("Please provide at least one OptionalModuleApi.", z);
        for (z88 z88Var : z88VarArr) {
            mif.i(z88Var, "Requested API must not be null.");
        }
        gp b = gp.b(Arrays.asList(z88VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new et7(0, true));
        }
        e2c b2 = f2c.b();
        b2.c = new lf4[]{g4e.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new iga(this, b, (byte) 16);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        e2c b = f2c.b();
        b.c = new lf4[]{y4e.a};
        b.a = new zzb(getCredentialRequest, (byte) 19);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Intent h() {
        int l2 = l();
        int i = l2 - 1;
        if (l2 != 0) {
            yo yoVar = this.e;
            Context context = this.a;
            if (i != 2) {
                if (i != 3) {
                    rud.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = rud.a(context, (GoogleSignInOptions) yoVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return rud.a(context, (GoogleSignInOptions) yoVar);
            }
            rud.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = rud.a(context, (GoogleSignInOptions) yoVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(p2c p2cVar) {
        e2c b = f2c.b();
        b.c = new lf4[]{d4e.a};
        b.b = false;
        b.a = new pf9(p2cVar, (byte) 23);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, db5 db5Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            mif.i(looper, "invalid null looper");
        }
        xj6 o2 = kn4.o(looper, db5Var, db5.class.getSimpleName());
        ty tyVar = new ty(this, o2);
        iga igaVar = new iga(tyVar, locationRequest, (byte) 20);
        ?? obj = new Object();
        obj.e = true;
        obj.a = igaVar;
        obj.b = tyVar;
        obj.c = o2;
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
        rud.a.a("Signing out", new Object[0]);
        rud.b(this.a);
        esd esdVar = this.i;
        if (z) {
            BasePendingResult wjbVar = new wjb(esdVar, (byte) 0);
            wjbVar.a(Status.e);
            basePendingResult = wjbVar;
        } else {
            pud pudVar = new pud(esdVar, (byte) 0);
            esdVar.b.d(1, pudVar);
            basePendingResult = pudVar;
        }
        return g2e.a(basePendingResult, new Object());
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            ua5 ua5Var = ua5.e;
            int c = ua5Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (ua5Var.a(c, context, null) == null && jy3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        e2c b = f2c.b();
        b.a = new zzb(this, strArr);
        b.c = new lf4[]{r4e.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

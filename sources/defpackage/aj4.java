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
public final class aj4 extends vb5 implements xm9 {
    public static final zp l = new zp("Fido.FIDO2_API", new f46((byte) 22), new Object());
    public static final zp m = new zp("IdentityCredentials.API", new f46((byte) 0), new Object());
    public static final zp n = new zp("ClientNotification.API", new f46((byte) 5), new Object());
    public static final zp o = new zp("ClientTelemetry.API", new f46((byte) 6), new Object());
    public static final zp p = new zp("ModuleInstall.API", new f46((byte) 4), new Object());
    public static final zp q = new zp("SmsRetriever.API", new f46((byte) 11), new Object());
    public static final zp r = new zp("LocationServices.API", new f46((byte) 14), new Object());
    public static final zp s = new zp("RecaptchaBase.API", new f46((byte) 19), new Object());
    public static final zp t = new zp("CloudMessaging.API", new f46((byte) 17), new Object());
    public static final zp u = new zp("CastApi.API", new f46((byte) 20), new Object());
    public static byte v = 1;

    public aj4(Context context, ub5 ub5Var) {
        super(context, v3f.a, u3f.a, ub5Var);
    }

    public final Task f(ka8... ka8VarArr) {
        boolean z;
        if (ka8VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        g4h.a("Please provide at least one OptionalModuleApi.", z);
        for (ka8 ka8Var : ka8VarArr) {
            g4h.i(ka8Var, "Requested API must not be null.");
        }
        eq b = eq.b(Arrays.asList(ka8VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new mu7(0, true));
        }
        knd b2 = lnd.b();
        b2.c = new ig4[]{dqf.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new l8b(this, b, (byte) 13);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        knd b = lnd.b();
        b.c = new ig4[]{vqf.a};
        b.a = new tee(getCredentialRequest, (byte) 15);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Intent h() {
        int l2 = l();
        int i = l2 - 1;
        if (l2 != 0) {
            wp wpVar = this.e;
            Context context = this.a;
            if (i != 2) {
                if (i != 3) {
                    lgf.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = lgf.a(context, (GoogleSignInOptions) wpVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return lgf.a(context, (GoogleSignInOptions) wpVar);
            }
            lgf.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = lgf.a(context, (GoogleSignInOptions) wpVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(vnd vndVar) {
        knd b = lnd.b();
        b.c = new ig4[]{cqf.a};
        b.b = false;
        b.a = new c89(vndVar, (byte) 29);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, fc5 fc5Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            g4h.i(looper, "invalid null looper");
        }
        al6 z = hk3.z(looper, fc5Var, fc5.class.getSimpleName());
        rz rzVar = new rz(this, z);
        l8b l8bVar = new l8b(rzVar, locationRequest, (byte) 17);
        ?? obj = new Object();
        obj.e = true;
        obj.a = l8bVar;
        obj.b = rzVar;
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
        lgf.a.a("Signing out", new Object[0]);
        lgf.b(this.a);
        xdf xdfVar = this.i;
        if (z) {
            BasePendingResult nlbVar = new nlb(xdfVar, (byte) 0);
            nlbVar.a(Status.e);
            basePendingResult = nlbVar;
        } else {
            jgf jgfVar = new jgf(xdfVar, (byte) 0);
            xdfVar.b.d(1, jgfVar);
            basePendingResult = jgfVar;
        }
        return gof.a(basePendingResult, new Object());
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            wb5 wb5Var = wb5.e;
            int c = wb5Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (wb5Var.a(c, context, null) == null && lz3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        knd b = lnd.b();
        b.a = new tee(this, strArr);
        b.c = new ig4[]{oqf.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

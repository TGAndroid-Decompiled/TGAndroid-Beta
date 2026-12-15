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
public final class qe4 extends d65 implements me9 {
    public static final ap l = new ap("Fido.FIDO2_API", new by5((byte) 22), new Object());
    public static final ap m = new ap("IdentityCredentials.API", new by5((byte) 0), new Object());
    public static final ap n = new ap("ClientNotification.API", new by5((byte) 5), new Object());
    public static final ap o = new ap("ClientTelemetry.API", new by5((byte) 6), new Object());
    public static final ap p = new ap("ModuleInstall.API", new by5((byte) 4), new Object());
    public static final ap q = new ap("SmsRetriever.API", new by5((byte) 11), new Object());
    public static final ap r = new ap("LocationServices.API", new by5((byte) 14), new Object());
    public static final ap s = new ap("RecaptchaBase.API", new by5((byte) 19), new Object());
    public static final ap t = new ap("CloudMessaging.API", new by5((byte) 17), new Object());
    public static final ap u = new ap("CastApi.API", new by5((byte) 20), new Object());
    public static byte v = 1;

    public qe4(Context context, c65 c65Var) {
        super(context, r7d.a, q7d.a, c65Var);
    }

    public final Task f(m28... m28VarArr) {
        boolean z;
        if (m28VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        l7f.a("Please provide at least one OptionalModuleApi.", z);
        for (m28 m28Var : m28VarArr) {
            l7f.i(m28Var, "Requested API must not be null.");
        }
        fp b = fp.b(Arrays.asList(m28VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new ln7(0, true));
        }
        aub b2 = bub.b();
        b2.c = new yb4[]{vtd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new sgc(this, b, false, (byte) 9);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        aub b = bub.b();
        b.c = new yb4[]{kud.a};
        b.a = new cjd(getCredentialRequest, (byte) 10);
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
                    bkd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = bkd.a(context, (GoogleSignInOptions) xoVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return bkd.a(context, (GoogleSignInOptions) xoVar);
            }
            bkd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = bkd.a(context, (GoogleSignInOptions) xoVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(oub oubVar) {
        aub b = bub.b();
        b.c = new yb4[]{utd.a};
        b.b = false;
        b.a = new a09(oubVar, (byte) 25);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, n65 n65Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            l7f.i(looper, "invalid null looper");
        }
        re6 j0 = w64.j0(looper, n65Var, n65.class.getSimpleName());
        oy oyVar = new oy(this, j0);
        sgc sgcVar = new sgc(oyVar, locationRequest, false, (byte) 12);
        ?? obj = new Object();
        obj.e = true;
        obj.a = sgcVar;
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
        bkd.a.a("Signing out", new Object[0]);
        bkd.b(this.a);
        phd phdVar = this.i;
        if (z) {
            BasePendingResult bcbVar = new bcb(phdVar, (byte) 0);
            bcbVar.a(Status.e);
            basePendingResult = bcbVar;
        } else {
            zjd zjdVar = new zjd(phdVar, (byte) 0);
            phdVar.b.d(1, zjdVar);
            basePendingResult = zjdVar;
        }
        return wrd.a(basePendingResult, new wtf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            e65 e65Var = e65.e;
            int c = e65Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (e65Var.a(c, context, null) == null && wv3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        aub b = bub.b();
        b.a = new cjd(this, strArr);
        b.c = new yb4[]{fud.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

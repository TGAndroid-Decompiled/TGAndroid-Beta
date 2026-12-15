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
public final class ne4 extends a65 implements ie9 {
    public static final ap l = new ap("Fido.FIDO2_API", new yx5((byte) 22), new Object());
    public static final ap m = new ap("IdentityCredentials.API", new yx5((byte) 0), new Object());
    public static final ap n = new ap("ClientNotification.API", new yx5((byte) 5), new Object());
    public static final ap o = new ap("ClientTelemetry.API", new yx5((byte) 6), new Object());
    public static final ap p = new ap("ModuleInstall.API", new yx5((byte) 4), new Object());
    public static final ap q = new ap("SmsRetriever.API", new yx5((byte) 11), new Object());
    public static final ap r = new ap("LocationServices.API", new yx5((byte) 14), new Object());
    public static final ap s = new ap("RecaptchaBase.API", new yx5((byte) 19), new Object());
    public static final ap t = new ap("CloudMessaging.API", new yx5((byte) 17), new Object());
    public static final ap u = new ap("CastApi.API", new yx5((byte) 20), new Object());
    public static byte v = 1;

    public ne4(Context context, z55 z55Var) {
        super(context, f7d.a, e7d.a, z55Var);
    }

    public final Task f(h28... h28VarArr) {
        boolean z;
        if (h28VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        z6f.a("Please provide at least one OptionalModuleApi.", z);
        for (h28 h28Var : h28VarArr) {
            z6f.i(h28Var, "Requested API must not be null.");
        }
        fp b = fp.b(Arrays.asList(h28VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new hn7(0, true));
        }
        qtb b2 = rtb.b();
        b2.c = new vb4[]{jtd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new bza(this, b, (byte) 12);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        qtb b = rtb.b();
        b.c = new vb4[]{ytd.a};
        b.a = new rid(getCredentialRequest, (byte) 10);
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
                    qjd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = qjd.a(context, (GoogleSignInOptions) xoVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return qjd.a(context, (GoogleSignInOptions) xoVar);
            }
            qjd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = qjd.a(context, (GoogleSignInOptions) xoVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(fub fubVar) {
        qtb b = rtb.b();
        b.c = new vb4[]{itd.a};
        b.b = false;
        b.a = new uz8(fubVar, (byte) 25);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, k65 k65Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            z6f.i(looper, "invalid null looper");
        }
        oe6 j0 = t64.j0(looper, k65Var, k65.class.getSimpleName());
        oy oyVar = new oy(this, j0);
        bza bzaVar = new bza(oyVar, locationRequest, (byte) 16);
        ?? obj = new Object();
        obj.e = true;
        obj.a = bzaVar;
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
        qjd.a.a("Signing out", new Object[0]);
        qjd.b(this.a);
        ehd ehdVar = this.i;
        if (z) {
            BasePendingResult xbbVar = new xbb(ehdVar, (byte) 0);
            xbbVar.a(Status.e);
            basePendingResult = xbbVar;
        } else {
            ojd ojdVar = new ojd(ehdVar, (byte) 0);
            ehdVar.b.d(1, ojdVar);
            basePendingResult = ojdVar;
        }
        return krd.a(basePendingResult, new ktf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            b65 b65Var = b65.e;
            int c = b65Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (b65Var.a(c, context, null) == null && tv3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        qtb b = rtb.b();
        b.a = new rid(this, strArr);
        b.c = new vb4[]{ttd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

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
public final class qe4 extends f65 implements oe9 {
    public static final ap l = new ap("Fido.FIDO2_API", new dy5((byte) 22), new Object());
    public static final ap m = new ap("IdentityCredentials.API", new dy5((byte) 0), new Object());
    public static final ap n = new ap("ClientNotification.API", new dy5((byte) 5), new Object());
    public static final ap o = new ap("ClientTelemetry.API", new dy5((byte) 6), new Object());
    public static final ap p = new ap("ModuleInstall.API", new dy5((byte) 4), new Object());
    public static final ap q = new ap("SmsRetriever.API", new dy5((byte) 11), new Object());
    public static final ap r = new ap("LocationServices.API", new dy5((byte) 14), new Object());
    public static final ap s = new ap("RecaptchaBase.API", new dy5((byte) 19), new Object());
    public static final ap t = new ap("CloudMessaging.API", new dy5((byte) 17), new Object());
    public static final ap u = new ap("CastApi.API", new dy5((byte) 20), new Object());
    public static byte v = 1;

    public qe4(Context context, e65 e65Var) {
        super(context, t7d.a, s7d.a, e65Var);
    }

    public final Task f(p28... p28VarArr) {
        boolean z;
        if (p28VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        n7f.a("Please provide at least one OptionalModuleApi.", z);
        for (p28 p28Var : p28VarArr) {
            n7f.i(p28Var, "Requested API must not be null.");
        }
        fp b = fp.b(Arrays.asList(p28VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new nn7(0, true));
        }
        dub b2 = eub.b();
        b2.c = new yb4[]{xtd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new ugc(this, b, false, (byte) 9);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        dub b = eub.b();
        b.c = new yb4[]{mud.a};
        b.a = new ejd(getCredentialRequest, (byte) 10);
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
                    dkd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = dkd.a(context, (GoogleSignInOptions) xoVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return dkd.a(context, (GoogleSignInOptions) xoVar);
            }
            dkd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = dkd.a(context, (GoogleSignInOptions) xoVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(qub qubVar) {
        dub b = eub.b();
        b.c = new yb4[]{wtd.a};
        b.b = false;
        b.a = new c09(qubVar, (byte) 25);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, p65 p65Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            n7f.i(looper, "invalid null looper");
        }
        te6 j0 = w64.j0(looper, p65Var, p65.class.getSimpleName());
        oy oyVar = new oy(this, j0);
        ugc ugcVar = new ugc(oyVar, locationRequest, false, (byte) 12);
        ?? obj = new Object();
        obj.e = true;
        obj.a = ugcVar;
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
        dkd.a.a("Signing out", new Object[0]);
        dkd.b(this.a);
        rhd rhdVar = this.i;
        if (z) {
            BasePendingResult dcbVar = new dcb(rhdVar, (byte) 0);
            dcbVar.a(Status.e);
            basePendingResult = dcbVar;
        } else {
            bkd bkdVar = new bkd(rhdVar, (byte) 0);
            rhdVar.b.d(1, bkdVar);
            basePendingResult = bkdVar;
        }
        return yrd.a(basePendingResult, new ytf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            g65 g65Var = g65.e;
            int c = g65Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (g65Var.a(c, context, null) == null && wv3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        dub b = eub.b();
        b.a = new ejd(this, strArr);
        b.c = new yb4[]{hud.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

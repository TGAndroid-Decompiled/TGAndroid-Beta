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
public final class hf4 extends t75 implements td9 {
    public static final mp l = new mp("Fido.FIDO2_API", new ry5((byte) 22), new Object());
    public static final mp m = new mp("IdentityCredentials.API", new ry5((byte) 0), new Object());
    public static final mp n = new mp("ClientNotification.API", new ry5((byte) 5), new Object());
    public static final mp o = new mp("ClientTelemetry.API", new ry5((byte) 6), new Object());
    public static final mp p = new mp("ModuleInstall.API", new ry5((byte) 4), new Object());
    public static final mp q = new mp("SmsRetriever.API", new ry5((byte) 11), new Object());
    public static final mp r = new mp("LocationServices.API", new ry5((byte) 14), new Object());
    public static final mp s = new mp("RecaptchaBase.API", new ry5((byte) 19), new Object());
    public static final mp t = new mp("CloudMessaging.API", new ry5((byte) 17), new Object());
    public static final mp u = new mp("CastApi.API", new ry5((byte) 20), new Object());
    public static byte v = 1;

    public hf4(Context context, s75 s75Var) {
        super(context, fuf.a, euf.a, s75Var);
    }

    public final Task f(t28... t28VarArr) {
        boolean z;
        if (t28VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        dvh.a("Please provide at least one OptionalModuleApi.", z);
        for (t28 t28Var : t28VarArr) {
            dvh.i(t28Var, "Requested API must not be null.");
        }
        rp b = rp.b(Arrays.asList(t28VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new jn7(0, true));
        }
        xee b2 = yee.b();
        b2.c = new sc4[]{mgg.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new cj9(this, b, false, (byte) 20);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        xee b = yee.b();
        b.c = new sc4[]{ujg.a};
        b.a = new x6b(getCredentialRequest, (byte) 23);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Intent h() {
        int l2 = l();
        int i = l2 - 1;
        if (l2 != 0) {
            jp jpVar = this.e;
            Context context = this.a;
            if (i != 2) {
                if (i != 3) {
                    t6g.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = t6g.a(context, (GoogleSignInOptions) jpVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return t6g.a(context, (GoogleSignInOptions) jpVar);
            }
            t6g.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = t6g.a(context, (GoogleSignInOptions) jpVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(hfe hfeVar) {
        xee b = yee.b();
        b.c = new sc4[]{kgg.a};
        b.b = false;
        b.a = new q19(hfeVar, (byte) 26);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, d85 d85Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            dvh.i(looper, "invalid null looper");
        }
        ve6 s0 = yd3.s0(looper, d85Var, d85.class.getSimpleName());
        cz czVar = new cz(this, s0);
        cj9 cj9Var = new cj9(czVar, locationRequest, false, (byte) 23);
        ?? obj = new Object();
        obj.e = true;
        obj.a = cj9Var;
        obj.b = czVar;
        obj.c = s0;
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
        t6g.a.a("Signing out", new Object[0]);
        t6g.b(this.a);
        h4g h4gVar = this.i;
        if (z) {
            BasePendingResult fabVar = new fab(h4gVar, (byte) 0);
            fabVar.a(Status.e);
            basePendingResult = fabVar;
        } else {
            r6g r6gVar = new r6g(h4gVar, (byte) 0);
            h4gVar.b.d(1, r6gVar);
            basePendingResult = r6gVar;
        }
        return peg.a(basePendingResult, new Object());
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            u75 u75Var = u75.e;
            int c = u75Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (u75Var.a(c, context, null) == null && kw3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        xee b = yee.b();
        b.a = new x6b(this, strArr);
        b.c = new sc4[]{bhg.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

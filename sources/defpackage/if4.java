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
public final class if4 extends u75 implements lf9 {
    public static final mp l = new mp("Fido.FIDO2_API", new sy5((byte) 22), new Object());
    public static final mp m = new mp("IdentityCredentials.API", new sy5((byte) 0), new Object());
    public static final mp n = new mp("ClientNotification.API", new sy5((byte) 5), new Object());
    public static final mp o = new mp("ClientTelemetry.API", new sy5((byte) 6), new Object());
    public static final mp p = new mp("ModuleInstall.API", new sy5((byte) 4), new Object());
    public static final mp q = new mp("SmsRetriever.API", new sy5((byte) 11), new Object());
    public static final mp r = new mp("LocationServices.API", new sy5((byte) 14), new Object());
    public static final mp s = new mp("RecaptchaBase.API", new sy5((byte) 19), new Object());
    public static final mp t = new mp("CloudMessaging.API", new sy5((byte) 17), new Object());
    public static final mp u = new mp("CastApi.API", new sy5((byte) 20), new Object());
    public static byte v = 1;

    public if4(Context context, t75 t75Var) {
        super(context, cyf.a, byf.a, t75Var);
    }

    public final Task f(k48... k48VarArr) {
        boolean z;
        if (k48VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        ryh.a("Please provide at least one OptionalModuleApi.", z);
        for (k48 k48Var : k48VarArr) {
            ryh.i(k48Var, "Requested API must not be null.");
        }
        rp b = rp.b(Arrays.asList(k48VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new oo7(0, true));
        }
        the b2 = uhe.b();
        b2.c = new tc4[]{ekg.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new uk9(this, b, false, (byte) 20);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        the b = uhe.b();
        b.c = new tc4[]{wkg.a};
        b.a = new ovf(getCredentialRequest, (byte) 13);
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
                    nag.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = nag.a(context, (GoogleSignInOptions) jpVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return nag.a(context, (GoogleSignInOptions) jpVar);
            }
            nag.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = nag.a(context, (GoogleSignInOptions) jpVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(die dieVar) {
        the b = uhe.b();
        b.c = new tc4[]{dkg.a};
        b.b = false;
        b.a = new h39(dieVar, (byte) 26);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, e85 e85Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            ryh.i(looper, "invalid null looper");
        }
        ze6 q0 = zd3.q0(looper, e85Var, e85.class.getSimpleName());
        cz czVar = new cz(this, q0);
        uk9 uk9Var = new uk9(czVar, locationRequest, false, (byte) 23);
        ?? obj = new Object();
        obj.e = true;
        obj.a = uk9Var;
        obj.b = czVar;
        obj.c = q0;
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
        nag.a.a("Signing out", new Object[0]);
        nag.b(this.a);
        b8g b8gVar = this.i;
        if (z) {
            BasePendingResult ybbVar = new ybb(b8gVar, (byte) 0);
            ybbVar.a(Status.e);
            basePendingResult = ybbVar;
        } else {
            lag lagVar = new lag(b8gVar, (byte) 0);
            b8gVar.b.d(1, lagVar);
            basePendingResult = lagVar;
        }
        return iig.a(basePendingResult, new Object());
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            v75 v75Var = v75.e;
            int c = v75Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (v75Var.a(c, context, null) == null && lw3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        the b = uhe.b();
        b.a = new q8b(this, strArr);
        b.c = new tc4[]{pkg.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

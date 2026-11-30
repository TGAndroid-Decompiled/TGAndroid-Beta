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
public final class sb4 extends y15 implements y89 {
    public static final zn l = new zn("Fido.FIDO2_API", new ut5((byte) 22), new Object());
    public static final zn m = new zn("IdentityCredentials.API", new ut5((byte) 0), new Object());
    public static final zn n = new zn("ClientNotification.API", new ut5((byte) 5), new Object());
    public static final zn o = new zn("ClientTelemetry.API", new ut5((byte) 6), new Object());
    public static final zn p = new zn("ModuleInstall.API", new ut5((byte) 4), new Object());
    public static final zn q = new zn("SmsRetriever.API", new ut5((byte) 11), new Object());
    public static final zn r = new zn("LocationServices.API", new ut5((byte) 14), new Object());
    public static final zn s = new zn("RecaptchaBase.API", new ut5((byte) 19), new Object());
    public static final zn t = new zn("CloudMessaging.API", new ut5((byte) 17), new Object());
    public static final zn u = new zn("CastApi.API", new ut5((byte) 20), new Object());
    public static byte v = 1;

    public sb4(Context context, x15 x15Var) {
        super(context, b1d.a, a1d.a, x15Var);
    }

    public final Task f(bx7... bx7VarArr) {
        boolean z;
        if (bx7VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        r0f.a("Please provide at least one OptionalModuleApi.", z);
        for (bx7 bx7Var : bx7VarArr) {
            r0f.i(bx7Var, "Requested API must not be null.");
        }
        fo b = fo.b(Arrays.asList(bx7VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new gj7(0, true));
        }
        tnb b2 = unb.b();
        b2.c = new l94[]{hnd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new ylc(this, b, false, (byte) 6);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        tnb b = unb.b();
        b.c = new l94[]{wnd.a};
        b.a = new a8e(getCredentialRequest, (byte) 4);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Intent h() {
        int l2 = l();
        int i = l2 - 1;
        if (l2 != 0) {
            wn wnVar = this.e;
            Context context = this.a;
            if (i != 2) {
                if (i != 3) {
                    odd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = odd.a(context, (GoogleSignInOptions) wnVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return odd.a(context, (GoogleSignInOptions) wnVar);
            }
            odd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = odd.a(context, (GoogleSignInOptions) wnVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(fob fobVar) {
        tnb b = unb.b();
        b.c = new l94[]{gnd.a};
        b.b = false;
        b.a = new es8(fobVar, (byte) 29);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, i25 i25Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            r0f.i(looper, "invalid null looper");
        }
        ga6 I = h44.I(looper, i25Var, i25.class.getSimpleName());
        qx qxVar = new qx(this, I);
        ylc ylcVar = new ylc(qxVar, locationRequest, false, (byte) 10);
        ?? obj = new Object();
        obj.e = true;
        obj.a = ylcVar;
        obj.b = qxVar;
        obj.c = I;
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
        odd.a.a("Signing out", new Object[0]);
        odd.b(this.a);
        dbd dbdVar = this.i;
        if (z) {
            BasePendingResult y5bVar = new y5b(dbdVar, (byte) 0);
            y5bVar.a(Status.e);
            basePendingResult = y5bVar;
        } else {
            mdd mddVar = new mdd(dbdVar, (byte) 0);
            dbdVar.b.d(1, mddVar);
            basePendingResult = mddVar;
        }
        return ild.a(basePendingResult, new jnf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            z15 z15Var = z15.e;
            int c = z15Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (z15Var.a(c, context, null) == null && jt3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        tnb b = unb.b();
        b.a = new a8e(this, strArr);
        b.c = new l94[]{rnd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

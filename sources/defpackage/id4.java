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
public final class id4 extends q35 implements sa9 {
    public static final mo l = new mo("Fido.FIDO2_API", new lv5((byte) 22), new Object());
    public static final mo m = new mo("IdentityCredentials.API", new lv5((byte) 0), new Object());
    public static final mo n = new mo("ClientNotification.API", new lv5((byte) 5), new Object());
    public static final mo o = new mo("ClientTelemetry.API", new lv5((byte) 6), new Object());
    public static final mo p = new mo("ModuleInstall.API", new lv5((byte) 4), new Object());
    public static final mo q = new mo("SmsRetriever.API", new lv5((byte) 11), new Object());
    public static final mo r = new mo("LocationServices.API", new lv5((byte) 14), new Object());
    public static final mo s = new mo("RecaptchaBase.API", new lv5((byte) 19), new Object());
    public static final mo t = new mo("CloudMessaging.API", new lv5((byte) 17), new Object());
    public static final mo u = new mo("CastApi.API", new lv5((byte) 20), new Object());
    public static byte v = 1;

    public id4(Context context, p35 p35Var) {
        super(context, d3d.a, c3d.a, p35Var);
    }

    public final Task f(vy7... vy7VarArr) {
        boolean z;
        if (vy7VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        u2f.a("Please provide at least one OptionalModuleApi.", z);
        for (vy7 vy7Var : vy7VarArr) {
            u2f.i(vy7Var, "Requested API must not be null.");
        }
        ro b = ro.b(Arrays.asList(vy7VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new zk7(0, true));
        }
        spb b2 = tpb.b();
        b2.c = new ab4[]{lpd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new pib(this, b, false, (byte) 11);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        spb b = tpb.b();
        b.c = new ab4[]{aqd.a};
        b.a = new mhe(getCredentialRequest, (byte) 3);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Intent h() {
        int l2 = l();
        int i = l2 - 1;
        if (l2 != 0) {
            jo joVar = this.e;
            Context context = this.a;
            if (i != 2) {
                if (i != 3) {
                    qfd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = qfd.a(context, (GoogleSignInOptions) joVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return qfd.a(context, (GoogleSignInOptions) joVar);
            }
            qfd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = qfd.a(context, (GoogleSignInOptions) joVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(fqb fqbVar) {
        spb b = tpb.b();
        b.c = new ab4[]{kpd.a};
        b.b = false;
        b.a = new xt8(fqbVar, (byte) 29);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, a45 a45Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            u2f.i(looper, "invalid null looper");
        }
        xb6 C = zo3.C(looper, a45Var, a45.class.getSimpleName());
        dy dyVar = new dy(this, C);
        pib pibVar = new pib(dyVar, locationRequest, false, (byte) 14);
        ?? obj = new Object();
        obj.e = true;
        obj.a = pibVar;
        obj.b = dyVar;
        obj.c = C;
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
        qfd.a.a("Signing out", new Object[0]);
        qfd.b(this.a);
        fdd fddVar = this.i;
        if (z) {
            BasePendingResult w7bVar = new w7b(fddVar, (byte) 0);
            w7bVar.a(Status.e);
            basePendingResult = w7bVar;
        } else {
            ofd ofdVar = new ofd(fddVar, (byte) 0);
            fddVar.b.d(1, ofdVar);
            basePendingResult = ofdVar;
        }
        return lnd.a(basePendingResult, new lpf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            r35 r35Var = r35.e;
            int c = r35Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (r35Var.a(c, context, null) == null && xu3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        spb b = tpb.b();
        b.a = new mhe(this, strArr);
        b.c = new ab4[]{vpd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

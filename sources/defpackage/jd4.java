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
public final class jd4 extends r35 implements ta9 {
    public static final mo l = new mo("Fido.FIDO2_API", new mv5((byte) 22), new Object());
    public static final mo m = new mo("IdentityCredentials.API", new mv5((byte) 0), new Object());
    public static final mo n = new mo("ClientNotification.API", new mv5((byte) 5), new Object());
    public static final mo o = new mo("ClientTelemetry.API", new mv5((byte) 6), new Object());
    public static final mo p = new mo("ModuleInstall.API", new mv5((byte) 4), new Object());
    public static final mo q = new mo("SmsRetriever.API", new mv5((byte) 11), new Object());
    public static final mo r = new mo("LocationServices.API", new mv5((byte) 14), new Object());
    public static final mo s = new mo("RecaptchaBase.API", new mv5((byte) 19), new Object());
    public static final mo t = new mo("CloudMessaging.API", new mv5((byte) 17), new Object());
    public static final mo u = new mo("CastApi.API", new mv5((byte) 20), new Object());
    public static byte v = 1;

    public jd4(Context context, q35 q35Var) {
        super(context, e3d.a, d3d.a, q35Var);
    }

    public final Task f(wy7... wy7VarArr) {
        boolean z;
        if (wy7VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.a("Please provide at least one OptionalModuleApi.", z);
        for (wy7 wy7Var : wy7VarArr) {
            v2f.i(wy7Var, "Requested API must not be null.");
        }
        ro b = ro.b(Arrays.asList(wy7VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new al7(0, true));
        }
        tpb b2 = upb.b();
        b2.c = new bb4[]{mpd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new qib(this, b, false, (byte) 11);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        tpb b = upb.b();
        b.c = new bb4[]{bqd.a};
        b.a = new nhe(getCredentialRequest, (byte) 3);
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
                    rfd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = rfd.a(context, (GoogleSignInOptions) joVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return rfd.a(context, (GoogleSignInOptions) joVar);
            }
            rfd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = rfd.a(context, (GoogleSignInOptions) joVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(gqb gqbVar) {
        tpb b = upb.b();
        b.c = new bb4[]{lpd.a};
        b.b = false;
        b.a = new yt8(gqbVar, (byte) 29);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, b45 b45Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            v2f.i(looper, "invalid null looper");
        }
        yb6 C = zo3.C(looper, b45Var, b45.class.getSimpleName());
        dy dyVar = new dy(this, C);
        qib qibVar = new qib(dyVar, locationRequest, false, (byte) 14);
        ?? obj = new Object();
        obj.e = true;
        obj.a = qibVar;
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
        rfd.a.a("Signing out", new Object[0]);
        rfd.b(this.a);
        gdd gddVar = this.i;
        if (z) {
            BasePendingResult x7bVar = new x7b(gddVar, (byte) 0);
            x7bVar.a(Status.e);
            basePendingResult = x7bVar;
        } else {
            pfd pfdVar = new pfd(gddVar, (byte) 0);
            gddVar.b.d(1, pfdVar);
            basePendingResult = pfdVar;
        }
        return mnd.a(basePendingResult, new mpf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            s35 s35Var = s35.e;
            int c = s35Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (s35Var.a(c, context, null) == null && xu3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        tpb b = upb.b();
        b.a = new nhe(this, strArr);
        b.c = new bb4[]{wpd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

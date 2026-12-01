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
public final class nc4 extends w25 implements y99 {
    public static final yn l = new yn("Fido.FIDO2_API", new ru5((byte) 22), new Object());
    public static final yn m = new yn("IdentityCredentials.API", new ru5((byte) 0), new Object());
    public static final yn n = new yn("ClientNotification.API", new ru5((byte) 5), new Object());
    public static final yn o = new yn("ClientTelemetry.API", new ru5((byte) 6), new Object());
    public static final yn p = new yn("ModuleInstall.API", new ru5((byte) 4), new Object());
    public static final yn q = new yn("SmsRetriever.API", new ru5((byte) 11), new Object());
    public static final yn r = new yn("LocationServices.API", new ru5((byte) 14), new Object());
    public static final yn s = new yn("RecaptchaBase.API", new ru5((byte) 19), new Object());
    public static final yn t = new yn("CloudMessaging.API", new ru5((byte) 17), new Object());
    public static final yn u = new yn("CastApi.API", new ru5((byte) 20), new Object());
    public static byte v = 1;

    public nc4(Context context, v25 v25Var) {
        super(context, b2d.a, a2d.a, v25Var);
    }

    public final Task f(cy7... cy7VarArr) {
        boolean z;
        if (cy7VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        t1f.a("Please provide at least one OptionalModuleApi.", z);
        for (cy7 cy7Var : cy7VarArr) {
            t1f.i(cy7Var, "Requested API must not be null.");
        }
        eo b = eo.b(Arrays.asList(cy7VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new gk7(0, true));
        }
        wob b2 = xob.b();
        b2.c = new ga4[]{iod.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new mob(this, b, false, (byte) 8);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        wob b = xob.b();
        b.c = new ga4[]{xod.a};
        b.a = new ksd(getCredentialRequest, (byte) 6);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Intent h() {
        int l2 = l();
        int i = l2 - 1;
        if (l2 != 0) {
            vn vnVar = this.e;
            Context context = this.a;
            if (i != 2) {
                if (i != 3) {
                    ned.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = ned.a(context, (GoogleSignInOptions) vnVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return ned.a(context, (GoogleSignInOptions) vnVar);
            }
            ned.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = ned.a(context, (GoogleSignInOptions) vnVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(ipb ipbVar) {
        wob b = xob.b();
        b.c = new ga4[]{hod.a};
        b.b = false;
        b.a = new fc9(ipbVar, (byte) 24);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, g35 g35Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            t1f.i(looper, "invalid null looper");
        }
        eb6 z = eo3.z(looper, g35Var, g35.class.getSimpleName());
        px pxVar = new px(this, z);
        mob mobVar = new mob(pxVar, locationRequest, false, (byte) 12);
        ?? obj = new Object();
        obj.e = true;
        obj.a = mobVar;
        obj.b = pxVar;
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
        ned.a.a("Signing out", new Object[0]);
        ned.b(this.a);
        dcd dcdVar = this.i;
        if (z) {
            BasePendingResult a7bVar = new a7b(dcdVar, (byte) 0);
            a7bVar.a(Status.e);
            basePendingResult = a7bVar;
        } else {
            led ledVar = new led(dcdVar, (byte) 0);
            dcdVar.b.d(1, ledVar);
            basePendingResult = ledVar;
        }
        return imd.a(basePendingResult, new iof((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            x25 x25Var = x25.e;
            int c = x25Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (x25Var.a(c, context, null) == null && du3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        wob b = xob.b();
        b.a = new ksd(this, strArr);
        b.c = new ga4[]{sod.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

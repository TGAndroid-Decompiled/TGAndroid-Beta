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
public final class sd4 extends a45 implements bc9 {
    public static final no l = new no("Fido.FIDO2_API", new vv5((byte) 22), new Object());
    public static final no m = new no("IdentityCredentials.API", new vv5((byte) 0), new Object());
    public static final no n = new no("ClientNotification.API", new vv5((byte) 5), new Object());
    public static final no o = new no("ClientTelemetry.API", new vv5((byte) 6), new Object());
    public static final no p = new no("ModuleInstall.API", new vv5((byte) 4), new Object());
    public static final no q = new no("SmsRetriever.API", new vv5((byte) 11), new Object());
    public static final no r = new no("LocationServices.API", new vv5((byte) 14), new Object());
    public static final no s = new no("RecaptchaBase.API", new vv5((byte) 19), new Object());
    public static final no t = new no("CloudMessaging.API", new vv5((byte) 17), new Object());
    public static final no u = new no("CastApi.API", new vv5((byte) 20), new Object());
    public static byte v = 1;

    public sd4(Context context, z35 z35Var) {
        super(context, t4d.a, s4d.a, z35Var);
    }

    public final Task f(e08... e08VarArr) {
        boolean z;
        if (e08VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        n4f.a("Please provide at least one OptionalModuleApi.", z);
        for (e08 e08Var : e08VarArr) {
            n4f.i(e08Var, "Requested API must not be null.");
        }
        so b = so.b(Arrays.asList(e08VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new ll7(0, true));
        }
        grb b2 = hrb.b();
        b2.c = new ab4[]{brd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new dkb(this, b, false, (byte) 11);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        grb b = hrb.b();
        b.c = new ab4[]{qrd.a};
        b.a = new hkd(getCredentialRequest, (byte) 8);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Intent h() {
        int l2 = l();
        int i = l2 - 1;
        if (l2 != 0) {
            ko koVar = this.e;
            Context context = this.a;
            if (i != 2) {
                if (i != 3) {
                    fhd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = fhd.a(context, (GoogleSignInOptions) koVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return fhd.a(context, (GoogleSignInOptions) koVar);
            }
            fhd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = fhd.a(context, (GoogleSignInOptions) koVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(trb trbVar) {
        grb b = hrb.b();
        b.c = new ab4[]{ard.a};
        b.b = false;
        b.a = new egd(trbVar, (byte) 0);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, k45 k45Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            n4f.i(looper, "invalid null looper");
        }
        jc6 u2 = ap3.u(looper, k45Var, k45.class.getSimpleName());
        ey eyVar = new ey(this, u2);
        dkb dkbVar = new dkb(eyVar, locationRequest, false, (byte) 14);
        ?? obj = new Object();
        obj.e = true;
        obj.a = dkbVar;
        obj.b = eyVar;
        obj.c = u2;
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
        fhd.a.a("Signing out", new Object[0]);
        fhd.b(this.a);
        ued uedVar = this.i;
        if (z) {
            BasePendingResult k9bVar = new k9b(uedVar, (byte) 0);
            k9bVar.a(Status.e);
            basePendingResult = k9bVar;
        } else {
            dhd dhdVar = new dhd(uedVar, (byte) 0);
            uedVar.b.d(1, dhdVar);
            basePendingResult = dhdVar;
        }
        return bpd.a(basePendingResult, new arf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            b45 b45Var = b45.e;
            int c = b45Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (b45Var.a(c, context, null) == null && zu3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        grb b = hrb.b();
        b.a = new hkd(this, strArr);
        b.c = new ab4[]{lrd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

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
public final class tb4 extends z15 implements z79 {
    public static final ap l = new ap("Fido.FIDO2_API", new mt5((byte) 22), new Object());
    public static final ap m = new ap("IdentityCredentials.API", new mt5((byte) 0), new Object());
    public static final ap n = new ap("ClientNotification.API", new mt5((byte) 5), new Object());
    public static final ap o = new ap("ClientTelemetry.API", new mt5((byte) 6), new Object());
    public static final ap p = new ap("ModuleInstall.API", new mt5((byte) 4), new Object());
    public static final ap q = new ap("SmsRetriever.API", new mt5((byte) 11), new Object());
    public static final ap r = new ap("LocationServices.API", new mt5((byte) 14), new Object());
    public static final ap s = new ap("RecaptchaBase.API", new mt5((byte) 19), new Object());
    public static final ap t = new ap("CloudMessaging.API", new mt5((byte) 17), new Object());
    public static final ap u = new ap("CastApi.API", new mt5((byte) 20), new Object());
    public static byte v = 1;

    public tb4(Context context, y15 y15Var) {
        super(context, vzc.a, uzc.a, y15Var);
    }

    public final Task f(dw7... dw7VarArr) {
        boolean z;
        if (dw7VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        hze.a("Please provide at least one OptionalModuleApi.", z);
        for (dw7 dw7Var : dw7VarArr) {
            hze.i(dw7Var, "Requested API must not be null.");
        }
        fp b = fp.b(Arrays.asList(dw7VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new zi7(0, true));
        }
        xmb b2 = ymb.b();
        b2.c = new da4[]{amd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new nmb(this, b, false, (byte) 8);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        xmb b = ymb.b();
        b.c = new da4[]{pmd.a};
        b.a = new u6e(getCredentialRequest, (byte) 4);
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
                    icd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = icd.a(context, (GoogleSignInOptions) xoVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return icd.a(context, (GoogleSignInOptions) xoVar);
            }
            icd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = icd.a(context, (GoogleSignInOptions) xoVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(jnb jnbVar) {
        xmb b = ymb.b();
        b.c = new da4[]{wld.a};
        b.b = false;
        b.a = new dr8(jnbVar, (byte) 29);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, j25 j25Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            hze.i(looper, "invalid null looper");
        }
        y96 I = a54.I(looper, j25Var, j25.class.getSimpleName());
        ry ryVar = new ry(this, I);
        nmb nmbVar = new nmb(ryVar, locationRequest, false, (byte) 12);
        ?? obj = new Object();
        obj.e = true;
        obj.a = nmbVar;
        obj.b = ryVar;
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
        icd.a.a("Signing out", new Object[0]);
        icd.b(this.a);
        x9d x9dVar = this.i;
        if (z) {
            BasePendingResult y4bVar = new y4b(x9dVar, (byte) 0);
            y4bVar.a(Status.e);
            basePendingResult = y4bVar;
        } else {
            gcd gcdVar = new gcd(x9dVar, (byte) 0);
            x9dVar.b.d(1, gcdVar);
            basePendingResult = gcdVar;
        }
        return zjd.a(basePendingResult, new dmf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            a25 a25Var = a25.e;
            int c = a25Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (a25Var.a(c, context, null) == null && eu3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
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
        xmb b = ymb.b();
        b.a = new u6e(this, strArr);
        b.c = new da4[]{kmd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}

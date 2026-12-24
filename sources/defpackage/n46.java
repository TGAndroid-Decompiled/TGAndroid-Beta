package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class n46 {
    public final byte a;

    public n46(byte b) {
        this.a = b;
    }

    public final yb5 a(Context context, Looper looper, am4 am4Var, Object obj, ec5 ec5Var, fc5 fc5Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                v3b v3bVar = (v3b) obj;
                Object obj2 = am4Var.f;
                Integer num = (Integer) am4Var.h;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new t3b(context, looper, am4Var, bundle, ec5Var, fc5Var);
            case 3:
                obj.getClass();
                throw new ClassCastException();
            case 4:
            case 5:
            case 6:
            case 8:
            case 11:
            case 14:
            case 15:
            case 17:
            case 19:
            default:
                switch (b) {
                    case 0:
                        context.getClass();
                        looper.getClass();
                        am4Var.getClass();
                        ((xp) obj).getClass();
                        return new yb5(352, am4Var, ec5Var, fc5Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        am4Var.getClass();
                        ((xp) obj).getClass();
                        return new yb5(429, am4Var, ec5Var, fc5Var, context, looper);
                    case 2:
                    case 3:
                    case 7:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                    case 16:
                    case 18:
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                    case 4:
                        xp xpVar = (xp) obj;
                        return new yb5(308, am4Var, ec5Var, fc5Var, context, looper);
                    case 5:
                        xp xpVar2 = (xp) obj;
                        return new yb5(449, am4Var, ec5Var, fc5Var, context, looper);
                    case 6:
                        return new ewd(context, looper, am4Var, (r4c) obj, ec5Var, fc5Var);
                    case 8:
                        hxd hxdVar = (hxd) obj;
                        return new owd(am4Var, ec5Var, fc5Var, context, looper);
                    case 11:
                        xp xpVar3 = (xp) obj;
                        return new yb5(126, am4Var, ec5Var, fc5Var, context, looper);
                    case 14:
                        xp xpVar4 = (xp) obj;
                        return new ige(am4Var, ec5Var, fc5Var, context, looper);
                    case 15:
                        xp xpVar5 = (xp) obj;
                        return new yb5(19, am4Var, ec5Var, fc5Var, context, looper);
                    case 17:
                        xp xpVar6 = (xp) obj;
                        return new yb5(457, am4Var, ec5Var, fc5Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        am4Var.getClass();
                        ((xp) obj).getClass();
                        return new yb5(380, am4Var, ec5Var, fc5Var, context, looper);
                }
            case 7:
                return new vwd(context, looper, am4Var, (uwd) obj, ec5Var, fc5Var);
            case 9:
                return new wwd(context, looper, am4Var, (GoogleSignInOptions) obj, ec5Var, fc5Var);
            case 10:
                return new yb5(40, am4Var, ec5Var, fc5Var, context, looper);
            case 12:
                ecd ecdVar = (ecd) obj;
                if (ecdVar == null) {
                    ecdVar = new ecd(new q20());
                }
                return new syd(ecdVar.a, am4Var, ec5Var, fc5Var, context, looper);
            case 13:
                lg1 lg1Var = (lg1) obj;
                zkf.i(lg1Var, "Setting the API options is required.");
                return new x9g(context, looper, am4Var, lg1Var.a, lg1Var.c, lg1Var.d, ec5Var, fc5Var);
            case 16:
                lg1 lg1Var2 = (lg1) obj;
                zkf.i(lg1Var2, "Setting the API options is required.");
                return new k9g(context, looper, am4Var, lg1Var2.a, lg1Var2.b, lg1Var2.c, ec5Var, fc5Var);
            case 18:
                nkd nkdVar = (nkd) obj;
                return new xcf(am4Var, ec5Var, fc5Var, context, looper);
            case 20:
                xp xpVar7 = (xp) obj;
                return new yb5(161, am4Var, ec5Var, fc5Var, context, looper);
            case 21:
                xp xpVar8 = (xp) obj;
                return new izd(am4Var, ec5Var, fc5Var, context, looper);
            case 22:
                xp xpVar9 = (xp) obj;
                return new yb5(148, am4Var, ec5Var, fc5Var, context, looper);
        }
    }
}

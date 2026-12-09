package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class ex5 {
    public final byte a;

    public ex5(byte b) {
        this.a = b;
    }

    public final h55 a(Context context, Looper looper, rg4 rg4Var, Object obj, n55 n55Var, o55 o55Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                fta ftaVar = (fta) obj;
                Object obj2 = rg4Var.f;
                Integer num = (Integer) rg4Var.h;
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
                return new dta(context, looper, rg4Var, bundle, n55Var, o55Var);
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
                        rg4Var.getClass();
                        ((vo) obj).getClass();
                        return new h55(352, rg4Var, n55Var, o55Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        rg4Var.getClass();
                        ((vo) obj).getClass();
                        return new h55(429, rg4Var, n55Var, o55Var, context, looper);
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
                        vo voVar = (vo) obj;
                        return new h55(308, rg4Var, n55Var, o55Var, context, looper);
                    case 5:
                        vo voVar2 = (vo) obj;
                        return new h55(449, rg4Var, n55Var, o55Var, context, looper);
                    case 6:
                        return new fhd(context, looper, rg4Var, (xsb) obj, n55Var, o55Var);
                    case 8:
                        hid hidVar = (hid) obj;
                        return new ohd(rg4Var, n55Var, o55Var, context, looper);
                    case 11:
                        vo voVar3 = (vo) obj;
                        return new h55(126, rg4Var, n55Var, o55Var, context, looper);
                    case 14:
                        vo voVar4 = (vo) obj;
                        return new n1e(rg4Var, n55Var, o55Var, context, looper);
                    case 15:
                        vo voVar5 = (vo) obj;
                        return new h55(19, rg4Var, n55Var, o55Var, context, looper);
                    case 17:
                        vo voVar6 = (vo) obj;
                        return new h55(457, rg4Var, n55Var, o55Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        rg4Var.getClass();
                        ((vo) obj).getClass();
                        return new h55(380, rg4Var, n55Var, o55Var, context, looper);
                }
            case 7:
                return new vhd(context, looper, rg4Var, (uhd) obj, n55Var, o55Var);
            case 9:
                return new whd(context, looper, rg4Var, (GoogleSignInOptions) obj, n55Var, o55Var);
            case 10:
                return new h55(40, rg4Var, n55Var, o55Var, context, looper);
            case 12:
                lxc lxcVar = (lxc) obj;
                if (lxcVar == null) {
                    lxcVar = new lxc(new m10());
                }
                return new sjd(lxcVar.a, rg4Var, n55Var, o55Var, context, looper);
            case 13:
                re1 re1Var = (re1) obj;
                o5f.i(re1Var, "Setting the API options is required.");
                return new hvf(context, looper, rg4Var, re1Var.a, re1Var.c, re1Var.d, n55Var, o55Var);
            case 16:
                re1 re1Var2 = (re1) obj;
                o5f.i(re1Var2, "Setting the API options is required.");
                return new tuf(context, looper, rg4Var, re1Var2.a, re1Var2.b, re1Var2.c, n55Var, o55Var);
            case 18:
                u5d u5dVar = (u5d) obj;
                return new fye(rg4Var, n55Var, o55Var, context, looper);
            case 20:
                vo voVar7 = (vo) obj;
                return new h55(161, rg4Var, n55Var, o55Var, context, looper);
            case 21:
                vo voVar8 = (vo) obj;
                return new lkd(rg4Var, n55Var, o55Var, context, looper);
            case 22:
                vo voVar9 = (vo) obj;
                return new h55(148, rg4Var, n55Var, o55Var, context, looper);
        }
    }
}

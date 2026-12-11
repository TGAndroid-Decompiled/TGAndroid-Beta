package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class cx5 {
    public final byte a;

    public cx5(byte b) {
        this.a = b;
    }

    public final h55 a(Context context, Looper looper, qg4 qg4Var, Object obj, n55 n55Var, o55 o55Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                ysa ysaVar = (ysa) obj;
                Object obj2 = qg4Var.f;
                Integer num = (Integer) qg4Var.h;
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
                return new wsa(context, looper, qg4Var, bundle, n55Var, o55Var);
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
                        qg4Var.getClass();
                        ((vo) obj).getClass();
                        return new h55(352, qg4Var, n55Var, o55Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        qg4Var.getClass();
                        ((vo) obj).getClass();
                        return new h55(429, qg4Var, n55Var, o55Var, context, looper);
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
                        return new h55(308, qg4Var, n55Var, o55Var, context, looper);
                    case 5:
                        vo voVar2 = (vo) obj;
                        return new h55(449, qg4Var, n55Var, o55Var, context, looper);
                    case 6:
                        return new xgd(context, looper, qg4Var, (ssb) obj, n55Var, o55Var);
                    case 8:
                        zhd zhdVar = (zhd) obj;
                        return new ghd(qg4Var, n55Var, o55Var, context, looper);
                    case 11:
                        vo voVar3 = (vo) obj;
                        return new h55(126, qg4Var, n55Var, o55Var, context, looper);
                    case 14:
                        vo voVar4 = (vo) obj;
                        return new g1e(qg4Var, n55Var, o55Var, context, looper);
                    case 15:
                        vo voVar5 = (vo) obj;
                        return new h55(19, qg4Var, n55Var, o55Var, context, looper);
                    case 17:
                        vo voVar6 = (vo) obj;
                        return new h55(457, qg4Var, n55Var, o55Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        qg4Var.getClass();
                        ((vo) obj).getClass();
                        return new h55(380, qg4Var, n55Var, o55Var, context, looper);
                }
            case 7:
                return new nhd(context, looper, qg4Var, (mhd) obj, n55Var, o55Var);
            case 9:
                return new ohd(context, looper, qg4Var, (GoogleSignInOptions) obj, n55Var, o55Var);
            case 10:
                return new h55(40, qg4Var, n55Var, o55Var, context, looper);
            case 12:
                cxc cxcVar = (cxc) obj;
                if (cxcVar == null) {
                    cxcVar = new cxc(new l10());
                }
                return new kjd(cxcVar.a, qg4Var, n55Var, o55Var, context, looper);
            case 13:
                qe1 qe1Var = (qe1) obj;
                f5f.i(qe1Var, "Setting the API options is required.");
                return new zuf(context, looper, qg4Var, qe1Var.a, qe1Var.c, qe1Var.d, n55Var, o55Var);
            case 16:
                qe1 qe1Var2 = (qe1) obj;
                f5f.i(qe1Var2, "Setting the API options is required.");
                return new luf(context, looper, qg4Var, qe1Var2.a, qe1Var2.b, qe1Var2.c, n55Var, o55Var);
            case 18:
                k5d k5dVar = (k5d) obj;
                return new wxe(qg4Var, n55Var, o55Var, context, looper);
            case 20:
                vo voVar7 = (vo) obj;
                return new h55(161, qg4Var, n55Var, o55Var, context, looper);
            case 21:
                vo voVar8 = (vo) obj;
                return new dkd(qg4Var, n55Var, o55Var, context, looper);
            case 22:
                vo voVar9 = (vo) obj;
                return new h55(148, qg4Var, n55Var, o55Var, context, looper);
        }
    }
}

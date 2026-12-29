package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class sy5 {
    public final byte a;

    public sy5(byte b) {
        this.a = b;
    }

    public final q75 a(Context context, Looper looper, bi4 bi4Var, Object obj, x75 x75Var, y75 y75Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                iua iuaVar = (iua) obj;
                Object obj2 = bi4Var.f;
                Integer num = (Integer) bi4Var.h;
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
                return new gua(context, looper, bi4Var, bundle, x75Var, y75Var);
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
                        bi4Var.getClass();
                        ((ip) obj).getClass();
                        return new q75(352, bi4Var, x75Var, y75Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        bi4Var.getClass();
                        ((ip) obj).getClass();
                        return new q75(429, bi4Var, x75Var, y75Var, context, looper);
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
                        ip ipVar = (ip) obj;
                        return new q75(308, bi4Var, x75Var, y75Var, context, looper);
                    case 5:
                        ip ipVar2 = (ip) obj;
                        return new q75(449, bi4Var, x75Var, y75Var, context, looper);
                    case 6:
                        return new n9g(context, looper, bi4Var, (eie) obj, x75Var, y75Var);
                    case 8:
                        qag qagVar = (qag) obj;
                        return new x9g(bi4Var, x75Var, y75Var, context, looper);
                    case 11:
                        ip ipVar3 = (ip) obj;
                        return new q75(126, bi4Var, x75Var, y75Var, context, looper);
                    case 14:
                        ip ipVar4 = (ip) obj;
                        return new qtg(bi4Var, x75Var, y75Var, context, looper);
                    case 15:
                        ip ipVar5 = (ip) obj;
                        return new q75(19, bi4Var, x75Var, y75Var, context, looper);
                    case 17:
                        ip ipVar6 = (ip) obj;
                        return new q75(457, bi4Var, x75Var, y75Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        bi4Var.getClass();
                        ((ip) obj).getClass();
                        return new q75(380, bi4Var, x75Var, y75Var, context, looper);
                }
            case 7:
                return new eag(context, looper, bi4Var, (dag) obj, x75Var, y75Var);
            case 9:
                return new fag(context, looper, bi4Var, (GoogleSignInOptions) obj, x75Var, y75Var);
            case 10:
                return new q75(40, bi4Var, x75Var, y75Var, context, looper);
            case 12:
                spf spfVar = (spf) obj;
                if (spfVar == null) {
                    spfVar = new spf(new z10());
                }
                return new acg(spfVar.a, bi4Var, x75Var, y75Var, context, looper);
            case 13:
                xe1 xe1Var = (xe1) obj;
                ryh.i(xe1Var, "Setting the API options is required.");
                return new fni(context, looper, bi4Var, xe1Var.a, xe1Var.c, xe1Var.d, x75Var, y75Var);
            case 16:
                xe1 xe1Var2 = (xe1) obj;
                ryh.i(xe1Var2, "Setting the API options is required.");
                return new smi(context, looper, bi4Var, xe1Var2.a, xe1Var2.b, xe1Var2.c, x75Var, y75Var);
            case 18:
                byf byfVar = (byf) obj;
                return new eqh(bi4Var, x75Var, y75Var, context, looper);
            case 20:
                ip ipVar7 = (ip) obj;
                return new q75(161, bi4Var, x75Var, y75Var, context, looper);
            case 21:
                ip ipVar8 = (ip) obj;
                return new qcg(bi4Var, x75Var, y75Var, context, looper);
            case 22:
                ip ipVar9 = (ip) obj;
                return new q75(148, bi4Var, x75Var, y75Var, context, looper);
        }
    }
}

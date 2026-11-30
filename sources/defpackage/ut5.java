package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class ut5 {
    public final byte a;

    public ut5(byte b) {
        this.a = b;
    }

    public final v15 a(Context context, Looper looper, ie4 ie4Var, Object obj, b25 b25Var, c25 c25Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                soa soaVar = (soa) obj;
                Object obj2 = ie4Var.f;
                Integer num = (Integer) ie4Var.h;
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
                return new qoa(context, looper, ie4Var, bundle, b25Var, c25Var);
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
                        ie4Var.getClass();
                        ((vn) obj).getClass();
                        return new v15(352, ie4Var, b25Var, c25Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        ie4Var.getClass();
                        ((vn) obj).getClass();
                        return new v15(429, ie4Var, b25Var, c25Var, context, looper);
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
                        vn vnVar = (vn) obj;
                        return new v15(308, ie4Var, b25Var, c25Var, context, looper);
                    case 5:
                        vn vnVar2 = (vn) obj;
                        return new v15(449, ie4Var, b25Var, c25Var, context, looper);
                    case 6:
                        return new ocd(context, looper, ie4Var, (gob) obj, b25Var, c25Var);
                    case 8:
                        rdd rddVar = (rdd) obj;
                        return new ycd(ie4Var, b25Var, c25Var, context, looper);
                    case 11:
                        vn vnVar3 = (vn) obj;
                        return new v15(126, ie4Var, b25Var, c25Var, context, looper);
                    case 14:
                        vn vnVar4 = (vn) obj;
                        return new xwd(ie4Var, b25Var, c25Var, context, looper);
                    case 15:
                        vn vnVar5 = (vn) obj;
                        return new v15(19, ie4Var, b25Var, c25Var, context, looper);
                    case 17:
                        vn vnVar6 = (vn) obj;
                        return new v15(457, ie4Var, b25Var, c25Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        ie4Var.getClass();
                        ((vn) obj).getClass();
                        return new v15(380, ie4Var, b25Var, c25Var, context, looper);
                }
            case 7:
                return new fdd(context, looper, ie4Var, (edd) obj, b25Var, c25Var);
            case 9:
                return new gdd(context, looper, ie4Var, (GoogleSignInOptions) obj, b25Var, c25Var);
            case 10:
                return new v15(40, ie4Var, b25Var, c25Var, context, looper);
            case 12:
                vsc vscVar = (vsc) obj;
                if (vscVar == null) {
                    vscVar = new vsc(new d00());
                }
                return new cfd(vscVar.a, ie4Var, b25Var, c25Var, context, looper);
            case 13:
                id1 id1Var = (id1) obj;
                r0f.i(id1Var, "Setting the API options is required.");
                return new qqf(context, looper, ie4Var, id1Var.a, id1Var.c, id1Var.d, b25Var, c25Var);
            case 16:
                id1 id1Var2 = (id1) obj;
                r0f.i(id1Var2, "Setting the API options is required.");
                return new dqf(context, looper, ie4Var, id1Var2.a, id1Var2.b, id1Var2.c, b25Var, c25Var);
            case 18:
                a1d a1dVar = (a1d) obj;
                return new qte(ie4Var, b25Var, c25Var, context, looper);
            case 20:
                vn vnVar7 = (vn) obj;
                return new v15(161, ie4Var, b25Var, c25Var, context, looper);
            case 21:
                vn vnVar8 = (vn) obj;
                return new vfd(ie4Var, b25Var, c25Var, context, looper);
            case 22:
                vn vnVar9 = (vn) obj;
                return new v15(148, ie4Var, b25Var, c25Var, context, looper);
        }
    }
}

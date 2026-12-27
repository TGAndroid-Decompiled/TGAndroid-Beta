package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class f46 {
    public final byte a;

    public f46(byte b) {
        this.a = b;
    }

    public final sb5 a(Context context, Looper looper, tl4 tl4Var, Object obj, yb5 yb5Var, zb5 zb5Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                n3b n3bVar = (n3b) obj;
                Object obj2 = tl4Var.f;
                Integer num = (Integer) tl4Var.h;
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
                return new l3b(context, looper, tl4Var, bundle, yb5Var, zb5Var);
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
                        tl4Var.getClass();
                        ((vp) obj).getClass();
                        return new sb5(352, tl4Var, yb5Var, zb5Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        tl4Var.getClass();
                        ((vp) obj).getClass();
                        return new sb5(429, tl4Var, yb5Var, zb5Var, context, looper);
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
                        vp vpVar = (vp) obj;
                        return new sb5(308, tl4Var, yb5Var, zb5Var, context, looper);
                    case 5:
                        vp vpVar2 = (vp) obj;
                        return new sb5(449, tl4Var, yb5Var, zb5Var, context, looper);
                    case 6:
                        return new kff(context, looper, tl4Var, (wnd) obj, yb5Var, zb5Var);
                    case 8:
                        ogf ogfVar = (ogf) obj;
                        return new vff(tl4Var, yb5Var, zb5Var, context, looper);
                    case 11:
                        vp vpVar3 = (vp) obj;
                        return new sb5(126, tl4Var, yb5Var, zb5Var, context, looper);
                    case 14:
                        vp vpVar4 = (vp) obj;
                        return new ozf(tl4Var, yb5Var, zb5Var, context, looper);
                    case 15:
                        vp vpVar5 = (vp) obj;
                        return new sb5(19, tl4Var, yb5Var, zb5Var, context, looper);
                    case 17:
                        vp vpVar6 = (vp) obj;
                        return new sb5(457, tl4Var, yb5Var, zb5Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        tl4Var.getClass();
                        ((vp) obj).getClass();
                        return new sb5(380, tl4Var, yb5Var, zb5Var, context, looper);
                }
            case 7:
                return new cgf(context, looper, tl4Var, (bgf) obj, yb5Var, zb5Var);
            case 9:
                return new dgf(context, looper, tl4Var, (GoogleSignInOptions) obj, yb5Var, zb5Var);
            case 10:
                return new sb5(40, tl4Var, yb5Var, zb5Var, context, looper);
            case 12:
                lve lveVar = (lve) obj;
                if (lveVar == null) {
                    lveVar = new lve(new o20());
                }
                return new zhf(lveVar.a, tl4Var, yb5Var, zb5Var, context, looper);
            case 13:
                fg1 fg1Var = (fg1) obj;
                g4h.i(fg1Var, "Setting the API options is required.");
                return new eth(context, looper, tl4Var, fg1Var.a, fg1Var.c, fg1Var.d, yb5Var, zb5Var);
            case 16:
                fg1 fg1Var2 = (fg1) obj;
                g4h.i(fg1Var2, "Setting the API options is required.");
                return new rsh(context, looper, tl4Var, fg1Var2.a, fg1Var2.b, fg1Var2.c, yb5Var, zb5Var);
            case 18:
                u3f u3fVar = (u3f) obj;
                return new dwg(tl4Var, yb5Var, zb5Var, context, looper);
            case 20:
                vp vpVar7 = (vp) obj;
                return new sb5(161, tl4Var, yb5Var, zb5Var, context, looper);
            case 21:
                vp vpVar8 = (vp) obj;
                return new pif(tl4Var, yb5Var, zb5Var, context, looper);
            case 22:
                vp vpVar9 = (vp) obj;
                return new sb5(148, tl4Var, yb5Var, zb5Var, context, looper);
        }
    }
}

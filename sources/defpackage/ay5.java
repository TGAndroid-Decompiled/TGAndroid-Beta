package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class ay5 {
    public final byte a;

    public ay5(byte b) {
        this.a = b;
    }

    public final y55 a(Context context, Looper looper, gh4 gh4Var, Object obj, f65 f65Var, g65 g65Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                kua kuaVar = (kua) obj;
                Object obj2 = gh4Var.f;
                Integer num = (Integer) gh4Var.h;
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
                return new iua(context, looper, gh4Var, bundle, f65Var, g65Var);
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
                        gh4Var.getClass();
                        ((wo) obj).getClass();
                        return new y55(352, gh4Var, f65Var, g65Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        gh4Var.getClass();
                        ((wo) obj).getClass();
                        return new y55(429, gh4Var, f65Var, g65Var, context, looper);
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
                        wo woVar = (wo) obj;
                        return new y55(308, gh4Var, f65Var, g65Var, context, looper);
                    case 5:
                        wo woVar2 = (wo) obj;
                        return new y55(449, gh4Var, f65Var, g65Var, context, looper);
                    case 6:
                        return new zid(context, looper, gh4Var, (nub) obj, f65Var, g65Var);
                    case 8:
                        ckd ckdVar = (ckd) obj;
                        return new jjd(gh4Var, f65Var, g65Var, context, looper);
                    case 11:
                        wo woVar3 = (wo) obj;
                        return new y55(126, gh4Var, f65Var, g65Var, context, looper);
                    case 14:
                        wo woVar4 = (wo) obj;
                        return new i3e(gh4Var, f65Var, g65Var, context, looper);
                    case 15:
                        wo woVar5 = (wo) obj;
                        return new y55(19, gh4Var, f65Var, g65Var, context, looper);
                    case 17:
                        wo woVar6 = (wo) obj;
                        return new y55(457, gh4Var, f65Var, g65Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        gh4Var.getClass();
                        ((wo) obj).getClass();
                        return new y55(380, gh4Var, f65Var, g65Var, context, looper);
                }
            case 7:
                return new qjd(context, looper, gh4Var, (pjd) obj, f65Var, g65Var);
            case 9:
                return new rjd(context, looper, gh4Var, (GoogleSignInOptions) obj, f65Var, g65Var);
            case 10:
                return new y55(40, gh4Var, f65Var, g65Var, context, looper);
            case 12:
                ezc ezcVar = (ezc) obj;
                if (ezcVar == null) {
                    ezcVar = new ezc(new l10());
                }
                return new nld(ezcVar.a, gh4Var, f65Var, g65Var, context, looper);
            case 13:
                ue1 ue1Var = (ue1) obj;
                j7f.i(ue1Var, "Setting the API options is required.");
                return new bxf(context, looper, gh4Var, ue1Var.a, ue1Var.c, ue1Var.d, f65Var, g65Var);
            case 16:
                ue1 ue1Var2 = (ue1) obj;
                j7f.i(ue1Var2, "Setting the API options is required.");
                return new owf(context, looper, gh4Var, ue1Var2.a, ue1Var2.b, ue1Var2.c, f65Var, g65Var);
            case 18:
                o7d o7dVar = (o7d) obj;
                return new zze(gh4Var, f65Var, g65Var, context, looper);
            case 20:
                wo woVar7 = (wo) obj;
                return new y55(161, gh4Var, f65Var, g65Var, context, looper);
            case 21:
                wo woVar8 = (wo) obj;
                return new gmd(gh4Var, f65Var, g65Var, context, looper);
            case 22:
                wo woVar9 = (wo) obj;
                return new y55(148, gh4Var, f65Var, g65Var, context, looper);
        }
    }
}

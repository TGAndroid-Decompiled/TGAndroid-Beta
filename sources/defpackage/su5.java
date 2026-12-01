package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class su5 {
    public final byte a;

    public su5(byte b) {
        this.a = b;
    }

    public final t25 a(Context context, Looper looper, ef4 ef4Var, Object obj, a35 a35Var, b35 b35Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                zpa zpaVar = (zpa) obj;
                Object obj2 = ef4Var.f;
                Integer num = (Integer) ef4Var.h;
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
                return new xpa(context, looper, ef4Var, bundle, a35Var, b35Var);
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
                        ef4Var.getClass();
                        ((un) obj).getClass();
                        return new t25(352, ef4Var, a35Var, b35Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        ef4Var.getClass();
                        ((un) obj).getClass();
                        return new t25(429, ef4Var, a35Var, b35Var, context, looper);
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
                        un unVar = (un) obj;
                        return new t25(308, ef4Var, a35Var, b35Var, context, looper);
                    case 5:
                        un unVar2 = (un) obj;
                        return new t25(449, ef4Var, a35Var, b35Var, context, looper);
                    case 6:
                        return new rdd(context, looper, ef4Var, (mpb) obj, a35Var, b35Var);
                    case 8:
                        ted tedVar = (ted) obj;
                        return new aed(ef4Var, a35Var, b35Var, context, looper);
                    case 11:
                        un unVar3 = (un) obj;
                        return new t25(126, ef4Var, a35Var, b35Var, context, looper);
                    case 14:
                        un unVar4 = (un) obj;
                        return new ayd(ef4Var, a35Var, b35Var, context, looper);
                    case 15:
                        un unVar5 = (un) obj;
                        return new t25(19, ef4Var, a35Var, b35Var, context, looper);
                    case 17:
                        un unVar6 = (un) obj;
                        return new t25(457, ef4Var, a35Var, b35Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        ef4Var.getClass();
                        ((un) obj).getClass();
                        return new t25(380, ef4Var, a35Var, b35Var, context, looper);
                }
            case 7:
                return new hed(context, looper, ef4Var, (ged) obj, a35Var, b35Var);
            case 9:
                return new ied(context, looper, ef4Var, (GoogleSignInOptions) obj, a35Var, b35Var);
            case 10:
                return new t25(40, ef4Var, a35Var, b35Var, context, looper);
            case 12:
                ytc ytcVar = (ytc) obj;
                if (ytcVar == null) {
                    ytcVar = new ytc(new o00());
                }
                return new fgd(ytcVar.a, ef4Var, a35Var, b35Var, context, looper);
            case 13:
                ud1 ud1Var = (ud1) obj;
                w1f.i(ud1Var, "Setting the API options is required.");
                return new srf(context, looper, ef4Var, ud1Var.a, ud1Var.c, ud1Var.d, a35Var, b35Var);
            case 16:
                ud1 ud1Var2 = (ud1) obj;
                w1f.i(ud1Var2, "Setting the API options is required.");
                return new frf(context, looper, ef4Var, ud1Var2.a, ud1Var2.b, ud1Var2.c, a35Var, b35Var);
            case 18:
                d2d d2dVar = (d2d) obj;
                return new sue(ef4Var, a35Var, b35Var, context, looper);
            case 20:
                un unVar7 = (un) obj;
                return new t25(161, ef4Var, a35Var, b35Var, context, looper);
            case 21:
                un unVar8 = (un) obj;
                return new ygd(ef4Var, a35Var, b35Var, context, looper);
            case 22:
                un unVar9 = (un) obj;
                return new t25(148, ef4Var, a35Var, b35Var, context, looper);
        }
    }
}

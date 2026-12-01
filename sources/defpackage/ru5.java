package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class ru5 {
    public final byte a;

    public ru5(byte b) {
        this.a = b;
    }

    public final s25 a(Context context, Looper looper, df4 df4Var, Object obj, z25 z25Var, a35 a35Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                aqa aqaVar = (aqa) obj;
                Object obj2 = df4Var.f;
                Integer num = (Integer) df4Var.h;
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
                return new ypa(context, looper, df4Var, bundle, z25Var, a35Var);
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
                        df4Var.getClass();
                        ((un) obj).getClass();
                        return new s25(352, df4Var, z25Var, a35Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        df4Var.getClass();
                        ((un) obj).getClass();
                        return new s25(429, df4Var, z25Var, a35Var, context, looper);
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
                        return new s25(308, df4Var, z25Var, a35Var, context, looper);
                    case 5:
                        un unVar2 = (un) obj;
                        return new s25(449, df4Var, z25Var, a35Var, context, looper);
                    case 6:
                        return new sdd(context, looper, df4Var, (opb) obj, z25Var, a35Var);
                    case 8:
                        ued uedVar = (ued) obj;
                        return new bed(df4Var, z25Var, a35Var, context, looper);
                    case 11:
                        un unVar3 = (un) obj;
                        return new s25(126, df4Var, z25Var, a35Var, context, looper);
                    case 14:
                        un unVar4 = (un) obj;
                        return new byd(df4Var, z25Var, a35Var, context, looper);
                    case 15:
                        un unVar5 = (un) obj;
                        return new s25(19, df4Var, z25Var, a35Var, context, looper);
                    case 17:
                        un unVar6 = (un) obj;
                        return new s25(457, df4Var, z25Var, a35Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        df4Var.getClass();
                        ((un) obj).getClass();
                        return new s25(380, df4Var, z25Var, a35Var, context, looper);
                }
            case 7:
                return new ied(context, looper, df4Var, (hed) obj, z25Var, a35Var);
            case 9:
                return new jed(context, looper, df4Var, (GoogleSignInOptions) obj, z25Var, a35Var);
            case 10:
                return new s25(40, df4Var, z25Var, a35Var, context, looper);
            case 12:
                auc aucVar = (auc) obj;
                if (aucVar == null) {
                    aucVar = new auc(new o00());
                }
                return new ggd(aucVar.a, df4Var, z25Var, a35Var, context, looper);
            case 13:
                ud1 ud1Var = (ud1) obj;
                x1f.i(ud1Var, "Setting the API options is required.");
                return new trf(context, looper, df4Var, ud1Var.a, ud1Var.c, ud1Var.d, z25Var, a35Var);
            case 16:
                ud1 ud1Var2 = (ud1) obj;
                x1f.i(ud1Var2, "Setting the API options is required.");
                return new grf(context, looper, df4Var, ud1Var2.a, ud1Var2.b, ud1Var2.c, z25Var, a35Var);
            case 18:
                e2d e2dVar = (e2d) obj;
                return new tue(df4Var, z25Var, a35Var, context, looper);
            case 20:
                un unVar7 = (un) obj;
                return new s25(161, df4Var, z25Var, a35Var, context, looper);
            case 21:
                un unVar8 = (un) obj;
                return new zgd(df4Var, z25Var, a35Var, context, looper);
            case 22:
                un unVar9 = (un) obj;
                return new s25(148, df4Var, z25Var, a35Var, context, looper);
        }
    }
}

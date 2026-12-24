package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class oy5 {
    public final byte a;

    public oy5(byte b) {
        this.a = b;
    }

    public final k65 a(Context context, Looper looper, eh4 eh4Var, Object obj, q65 q65Var, r65 r65Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                ewa ewaVar = (ewa) obj;
                Object obj2 = eh4Var.f;
                Integer num = (Integer) eh4Var.h;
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
                return new cwa(context, looper, eh4Var, bundle, q65Var, r65Var);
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
                        eh4Var.getClass();
                        ((wo) obj).getClass();
                        return new k65(352, eh4Var, q65Var, r65Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        eh4Var.getClass();
                        ((wo) obj).getClass();
                        return new k65(429, eh4Var, q65Var, r65Var, context, looper);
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
                        return new k65(308, eh4Var, q65Var, r65Var, context, looper);
                    case 5:
                        wo woVar2 = (wo) obj;
                        return new k65(449, eh4Var, q65Var, r65Var, context, looper);
                    case 6:
                        return new mmd(context, looper, eh4Var, (xwb) obj, q65Var, r65Var);
                    case 8:
                        ond ondVar = (ond) obj;
                        return new vmd(eh4Var, q65Var, r65Var, context, looper);
                    case 11:
                        wo woVar3 = (wo) obj;
                        return new k65(126, eh4Var, q65Var, r65Var, context, looper);
                    case 14:
                        wo woVar4 = (wo) obj;
                        return new v6e(eh4Var, q65Var, r65Var, context, looper);
                    case 15:
                        wo woVar5 = (wo) obj;
                        return new k65(19, eh4Var, q65Var, r65Var, context, looper);
                    case 17:
                        wo woVar6 = (wo) obj;
                        return new k65(457, eh4Var, q65Var, r65Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        eh4Var.getClass();
                        ((wo) obj).getClass();
                        return new k65(380, eh4Var, q65Var, r65Var, context, looper);
                }
            case 7:
                return new cnd(context, looper, eh4Var, (bnd) obj, q65Var, r65Var);
            case 9:
                return new dnd(context, looper, eh4Var, (GoogleSignInOptions) obj, q65Var, r65Var);
            case 10:
                return new k65(40, eh4Var, q65Var, r65Var, context, looper);
            case 12:
                p2d p2dVar = (p2d) obj;
                if (p2dVar == null) {
                    p2dVar = new p2d(new l10());
                }
                return new zod(p2dVar.a, eh4Var, q65Var, r65Var, context, looper);
            case 13:
                qe1 qe1Var = (qe1) obj;
                raf.i(qe1Var, "Setting the API options is required.");
                return new n0g(context, looper, eh4Var, qe1Var.a, qe1Var.c, qe1Var.d, q65Var, r65Var);
            case 16:
                qe1 qe1Var2 = (qe1) obj;
                raf.i(qe1Var2, "Setting the API options is required.");
                return new a0g(context, looper, eh4Var, qe1Var2.a, qe1Var2.b, qe1Var2.c, q65Var, r65Var);
            case 18:
                zad zadVar = (zad) obj;
                return new l3f(eh4Var, q65Var, r65Var, context, looper);
            case 20:
                wo woVar7 = (wo) obj;
                return new k65(161, eh4Var, q65Var, r65Var, context, looper);
            case 21:
                wo woVar8 = (wo) obj;
                return new spd(eh4Var, q65Var, r65Var, context, looper);
            case 22:
                wo woVar9 = (wo) obj;
                return new k65(148, eh4Var, q65Var, r65Var, context, looper);
        }
    }
}

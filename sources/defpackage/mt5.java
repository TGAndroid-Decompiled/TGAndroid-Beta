package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class mt5 {
    public final byte a;

    public mt5(byte b) {
        this.a = b;
    }

    public final w15 a(Context context, Looper looper, q0c q0cVar, Object obj, c25 c25Var, d25 d25Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                una unaVar = (una) obj;
                Object obj2 = q0cVar.f;
                Integer num = (Integer) q0cVar.h;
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
                return new sna(context, looper, q0cVar, bundle, c25Var, d25Var);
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
                        q0cVar.getClass();
                        ((wo) obj).getClass();
                        return new w15(352, c25Var, d25Var, q0cVar, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        q0cVar.getClass();
                        ((wo) obj).getClass();
                        return new w15(429, c25Var, d25Var, q0cVar, context, looper);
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
                        return new w15(308, c25Var, d25Var, q0cVar, context, looper);
                    case 5:
                        wo woVar2 = (wo) obj;
                        return new w15(449, c25Var, d25Var, q0cVar, context, looper);
                    case 6:
                        return new ibd(context, looper, q0cVar, (knb) obj, c25Var, d25Var);
                    case 8:
                        lcd lcdVar = (lcd) obj;
                        return new sbd(c25Var, d25Var, q0cVar, context, looper);
                    case 11:
                        wo woVar3 = (wo) obj;
                        return new w15(126, c25Var, d25Var, q0cVar, context, looper);
                    case 14:
                        wo woVar4 = (wo) obj;
                        return new rvd(c25Var, d25Var, q0cVar, context, looper);
                    case 15:
                        wo woVar5 = (wo) obj;
                        return new w15(19, c25Var, d25Var, q0cVar, context, looper);
                    case 17:
                        wo woVar6 = (wo) obj;
                        return new w15(457, c25Var, d25Var, q0cVar, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        q0cVar.getClass();
                        ((wo) obj).getClass();
                        return new w15(380, c25Var, d25Var, q0cVar, context, looper);
                }
            case 7:
                return new zbd(context, looper, q0cVar, (ybd) obj, c25Var, d25Var);
            case 9:
                return new acd(context, looper, q0cVar, (GoogleSignInOptions) obj, c25Var, d25Var);
            case 10:
                return new w15(40, c25Var, d25Var, q0cVar, context, looper);
            case 12:
                vrc vrcVar = (vrc) obj;
                if (vrcVar == null) {
                    vrcVar = new vrc(new d10());
                }
                return new wdd(vrcVar.a, c25Var, d25Var, q0cVar, context, looper);
            case 13:
                he1 he1Var = (he1) obj;
                hze.i(he1Var, "Setting the API options is required.");
                return new kpf(context, looper, q0cVar, he1Var.a, he1Var.c, he1Var.d, c25Var, d25Var);
            case 16:
                he1 he1Var2 = (he1) obj;
                hze.i(he1Var2, "Setting the API options is required.");
                return new xof(context, looper, q0cVar, he1Var2.a, he1Var2.b, he1Var2.c, c25Var, d25Var);
            case 18:
                uzc uzcVar = (uzc) obj;
                return new jse(c25Var, d25Var, q0cVar, context, looper);
            case 20:
                wo woVar7 = (wo) obj;
                return new w15(161, c25Var, d25Var, q0cVar, context, looper);
            case 21:
                wo woVar8 = (wo) obj;
                return new ped(c25Var, d25Var, q0cVar, context, looper);
            case 22:
                wo woVar9 = (wo) obj;
                return new w15(148, c25Var, d25Var, q0cVar, context, looper);
        }
    }
}

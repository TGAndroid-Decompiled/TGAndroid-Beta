package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class rs5 {
    public final byte a;

    public rs5(byte b) {
        this.a = b;
    }

    public final a15 a(Context context, Looper looper, f0c f0cVar, Object obj, h15 h15Var, i15 i15Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                lna lnaVar = (lna) obj;
                Object obj2 = f0cVar.f;
                Integer num = (Integer) f0cVar.h;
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
                return new jna(context, looper, f0cVar, bundle, h15Var, i15Var);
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
                        f0cVar.getClass();
                        ((un) obj).getClass();
                        return new a15(352, h15Var, i15Var, f0cVar, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        f0cVar.getClass();
                        ((un) obj).getClass();
                        return new a15(429, h15Var, i15Var, f0cVar, context, looper);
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
                        return new a15(308, h15Var, i15Var, f0cVar, context, looper);
                    case 5:
                        un unVar2 = (un) obj;
                        return new a15(449, h15Var, i15Var, f0cVar, context, looper);
                    case 6:
                        return new wad(context, looper, f0cVar, (ymb) obj, h15Var, i15Var);
                    case 8:
                        ybd ybdVar = (ybd) obj;
                        return new fbd(h15Var, i15Var, f0cVar, context, looper);
                    case 11:
                        un unVar3 = (un) obj;
                        return new a15(126, h15Var, i15Var, f0cVar, context, looper);
                    case 14:
                        un unVar4 = (un) obj;
                        return new evd(h15Var, i15Var, f0cVar, context, looper);
                    case 15:
                        un unVar5 = (un) obj;
                        return new a15(19, h15Var, i15Var, f0cVar, context, looper);
                    case 17:
                        un unVar6 = (un) obj;
                        return new a15(457, h15Var, i15Var, f0cVar, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        f0cVar.getClass();
                        ((un) obj).getClass();
                        return new a15(380, h15Var, i15Var, f0cVar, context, looper);
                }
            case 7:
                return new mbd(context, looper, f0cVar, (lbd) obj, h15Var, i15Var);
            case 9:
                return new nbd(context, looper, f0cVar, (GoogleSignInOptions) obj, h15Var, i15Var);
            case 10:
                return new a15(40, h15Var, i15Var, f0cVar, context, looper);
            case 12:
                lrc lrcVar = (lrc) obj;
                if (lrcVar == null) {
                    lrcVar = new lrc(new d00());
                }
                return new kdd(lrcVar.a, h15Var, i15Var, f0cVar, context, looper);
            case 13:
                id1 id1Var = (id1) obj;
                vye.i(id1Var, "Setting the API options is required.");
                return new yof(context, looper, f0cVar, id1Var.a, id1Var.c, id1Var.d, h15Var, i15Var);
            case 16:
                id1 id1Var2 = (id1) obj;
                vye.i(id1Var2, "Setting the API options is required.");
                return new lof(context, looper, f0cVar, id1Var2.a, id1Var2.b, id1Var2.c, h15Var, i15Var);
            case 18:
                kzc kzcVar = (kzc) obj;
                return new xre(h15Var, i15Var, f0cVar, context, looper);
            case 20:
                un unVar7 = (un) obj;
                return new a15(161, h15Var, i15Var, f0cVar, context, looper);
            case 21:
                un unVar8 = (un) obj;
                return new ded(h15Var, i15Var, f0cVar, context, looper);
            case 22:
                un unVar9 = (un) obj;
                return new a15(148, h15Var, i15Var, f0cVar, context, looper);
        }
    }
}

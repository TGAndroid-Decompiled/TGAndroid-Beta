package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class k46 {
    public final byte a;

    public k46(byte b) {
        this.a = b;
    }

    public final vb5 a(Context context, Looper looper, yl4 yl4Var, Object obj, bc5 bc5Var, cc5 cc5Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                v2b v2bVar = (v2b) obj;
                Object obj2 = yl4Var.f;
                Integer num = (Integer) yl4Var.h;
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
                return new t2b(context, looper, yl4Var, bundle, bc5Var, cc5Var);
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
                        yl4Var.getClass();
                        ((xp) obj).getClass();
                        return new vb5(352, yl4Var, bc5Var, cc5Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        yl4Var.getClass();
                        ((xp) obj).getClass();
                        return new vb5(429, yl4Var, bc5Var, cc5Var, context, looper);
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
                        xp xpVar = (xp) obj;
                        return new vb5(308, yl4Var, bc5Var, cc5Var, context, looper);
                    case 5:
                        xp xpVar2 = (xp) obj;
                        return new vb5(449, yl4Var, bc5Var, cc5Var, context, looper);
                    case 6:
                        return new vud(context, looper, yl4Var, (l3c) obj, bc5Var, cc5Var);
                    case 8:
                        yvd yvdVar = (yvd) obj;
                        return new fvd(yl4Var, bc5Var, cc5Var, context, looper);
                    case 11:
                        xp xpVar3 = (xp) obj;
                        return new vb5(126, yl4Var, bc5Var, cc5Var, context, looper);
                    case 14:
                        xp xpVar4 = (xp) obj;
                        return new zee(yl4Var, bc5Var, cc5Var, context, looper);
                    case 15:
                        xp xpVar5 = (xp) obj;
                        return new vb5(19, yl4Var, bc5Var, cc5Var, context, looper);
                    case 17:
                        xp xpVar6 = (xp) obj;
                        return new vb5(457, yl4Var, bc5Var, cc5Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        yl4Var.getClass();
                        ((xp) obj).getClass();
                        return new vb5(380, yl4Var, bc5Var, cc5Var, context, looper);
                }
            case 7:
                return new mvd(context, looper, yl4Var, (lvd) obj, bc5Var, cc5Var);
            case 9:
                return new nvd(context, looper, yl4Var, (GoogleSignInOptions) obj, bc5Var, cc5Var);
            case 10:
                return new vb5(40, yl4Var, bc5Var, cc5Var, context, looper);
            case 12:
                uad uadVar = (uad) obj;
                if (uadVar == null) {
                    uadVar = new uad(new q20());
                }
                return new jxd(uadVar.a, yl4Var, bc5Var, cc5Var, context, looper);
            case 13:
                jg1 jg1Var = (jg1) obj;
                rjf.i(jg1Var, "Setting the API options is required.");
                return new o8g(context, looper, yl4Var, jg1Var.a, jg1Var.c, jg1Var.d, bc5Var, cc5Var);
            case 16:
                jg1 jg1Var2 = (jg1) obj;
                rjf.i(jg1Var2, "Setting the API options is required.");
                return new b8g(context, looper, yl4Var, jg1Var2.a, jg1Var2.b, jg1Var2.c, bc5Var, cc5Var);
            case 18:
                ejd ejdVar = (ejd) obj;
                return new obf(yl4Var, bc5Var, cc5Var, context, looper);
            case 20:
                xp xpVar7 = (xp) obj;
                return new vb5(161, yl4Var, bc5Var, cc5Var, context, looper);
            case 21:
                xp xpVar8 = (xp) obj;
                return new zxd(yl4Var, bc5Var, cc5Var, context, looper);
            case 22:
                xp xpVar9 = (xp) obj;
                return new vb5(148, yl4Var, bc5Var, cc5Var, context, looper);
        }
    }
}

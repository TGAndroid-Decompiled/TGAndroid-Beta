package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class iv5 {
    public final byte a;

    public iv5(byte b) {
        this.a = b;
    }

    public final w45 a(Context context, Looper looper, xf4 xf4Var, Object obj, c55 c55Var, d55 d55Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                rna rnaVar = (rna) obj;
                Object obj2 = xf4Var.f;
                Integer num = (Integer) xf4Var.h;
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
                return new pna(context, looper, xf4Var, bundle, c55Var, d55Var);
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
                        xf4Var.getClass();
                        ((kp) obj).getClass();
                        return new w45(352, xf4Var, c55Var, d55Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        xf4Var.getClass();
                        ((kp) obj).getClass();
                        return new w45(429, xf4Var, c55Var, d55Var, context, looper);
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
                        kp kpVar = (kp) obj;
                        return new w45(308, xf4Var, c55Var, d55Var, context, looper);
                    case 5:
                        kp kpVar2 = (kp) obj;
                        return new w45(449, xf4Var, c55Var, d55Var, context, looper);
                    case 6:
                        return new dhg(context, looper, xf4Var, (gre) obj, c55Var, d55Var);
                    case 8:
                        fig figVar = (fig) obj;
                        return new mhg(xf4Var, c55Var, d55Var, context, looper);
                    case 11:
                        kp kpVar3 = (kp) obj;
                        return new w45(126, xf4Var, c55Var, d55Var, context, looper);
                    case 14:
                        kp kpVar4 = (kp) obj;
                        return new e1h(xf4Var, c55Var, d55Var, context, looper);
                    case 15:
                        kp kpVar5 = (kp) obj;
                        return new w45(19, xf4Var, c55Var, d55Var, context, looper);
                    case 17:
                        kp kpVar6 = (kp) obj;
                        return new w45(457, xf4Var, c55Var, d55Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        xf4Var.getClass();
                        ((kp) obj).getClass();
                        return new w45(380, xf4Var, c55Var, d55Var, context, looper);
                }
            case 7:
                return new thg(context, looper, xf4Var, (shg) obj, c55Var, d55Var);
            case 9:
                return new uhg(context, looper, xf4Var, (GoogleSignInOptions) obj, c55Var, d55Var);
            case 10:
                return new w45(40, xf4Var, c55Var, d55Var, context, looper);
            case 12:
                vxf vxfVar = (vxf) obj;
                if (vxfVar == null) {
                    vxfVar = new vxf(new u10());
                }
                return new pjg(vxfVar.a, xf4Var, c55Var, d55Var, context, looper);
            case 13:
                ie1 ie1Var = (ie1) obj;
                z6i.i(ie1Var, "Setting the API options is required.");
                return new qui(context, looper, xf4Var, ie1Var.a, ie1Var.c, ie1Var.d, c55Var, d55Var);
            case 16:
                ie1 ie1Var2 = (ie1) obj;
                z6i.i(ie1Var2, "Setting the API options is required.");
                return new dui(context, looper, xf4Var, ie1Var2.a, ie1Var2.b, ie1Var2.c, c55Var, d55Var);
            case 18:
                u5g u5gVar = (u5g) obj;
                return new sxh(xf4Var, c55Var, d55Var, context, looper);
            case 20:
                kp kpVar7 = (kp) obj;
                return new w45(161, xf4Var, c55Var, d55Var, context, looper);
            case 21:
                kp kpVar8 = (kp) obj;
                return new fkg(xf4Var, c55Var, d55Var, context, looper);
            case 22:
                kp kpVar9 = (kp) obj;
                return new w45(148, xf4Var, c55Var, d55Var, context, looper);
        }
    }
}

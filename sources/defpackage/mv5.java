package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class mv5 {
    public final byte a;

    public mv5(byte b) {
        this.a = b;
    }

    public final n35 a(Context context, Looper looper, zf4 zf4Var, Object obj, u35 u35Var, v35 v35Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                qqa qqaVar = (qqa) obj;
                Object obj2 = zf4Var.f;
                Integer num = (Integer) zf4Var.h;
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
                return new oqa(context, looper, zf4Var, bundle, u35Var, v35Var);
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
                        zf4Var.getClass();
                        ((io) obj).getClass();
                        return new n35(352, zf4Var, u35Var, v35Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        zf4Var.getClass();
                        ((io) obj).getClass();
                        return new n35(429, zf4Var, u35Var, v35Var, context, looper);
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
                        io ioVar = (io) obj;
                        return new n35(308, zf4Var, u35Var, v35Var, context, looper);
                    case 5:
                        io ioVar2 = (io) obj;
                        return new n35(449, zf4Var, u35Var, v35Var, context, looper);
                    case 6:
                        return new red(context, looper, zf4Var, (hqb) obj, u35Var, v35Var);
                    case 8:
                        ufd ufdVar = (ufd) obj;
                        return new bfd(zf4Var, u35Var, v35Var, context, looper);
                    case 11:
                        io ioVar3 = (io) obj;
                        return new n35(126, zf4Var, u35Var, v35Var, context, looper);
                    case 14:
                        io ioVar4 = (io) obj;
                        return new bzd(zf4Var, u35Var, v35Var, context, looper);
                    case 15:
                        io ioVar5 = (io) obj;
                        return new n35(19, zf4Var, u35Var, v35Var, context, looper);
                    case 17:
                        io ioVar6 = (io) obj;
                        return new n35(457, zf4Var, u35Var, v35Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        zf4Var.getClass();
                        ((io) obj).getClass();
                        return new n35(380, zf4Var, u35Var, v35Var, context, looper);
                }
            case 7:
                return new ifd(context, looper, zf4Var, (hfd) obj, u35Var, v35Var);
            case 9:
                return new jfd(context, looper, zf4Var, (GoogleSignInOptions) obj, u35Var, v35Var);
            case 10:
                return new n35(40, zf4Var, u35Var, v35Var, context, looper);
            case 12:
                vuc vucVar = (vuc) obj;
                if (vucVar == null) {
                    vucVar = new vuc(new b10());
                }
                return new fhd(vucVar.a, zf4Var, u35Var, v35Var, context, looper);
            case 13:
                ge1 ge1Var = (ge1) obj;
                v2f.i(ge1Var, "Setting the API options is required.");
                return new tsf(context, looper, zf4Var, ge1Var.a, ge1Var.c, ge1Var.d, u35Var, v35Var);
            case 16:
                ge1 ge1Var2 = (ge1) obj;
                v2f.i(ge1Var2, "Setting the API options is required.");
                return new gsf(context, looper, zf4Var, ge1Var2.a, ge1Var2.b, ge1Var2.c, u35Var, v35Var);
            case 18:
                d3d d3dVar = (d3d) obj;
                return new rve(zf4Var, u35Var, v35Var, context, looper);
            case 20:
                io ioVar7 = (io) obj;
                return new n35(161, zf4Var, u35Var, v35Var, context, looper);
            case 21:
                io ioVar8 = (io) obj;
                return new yhd(zf4Var, u35Var, v35Var, context, looper);
            case 22:
                io ioVar9 = (io) obj;
                return new n35(148, zf4Var, u35Var, v35Var, context, looper);
        }
    }
}

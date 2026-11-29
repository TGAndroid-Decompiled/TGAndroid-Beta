package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class j78 implements rfc {
    public final byte a;
    public final x88 b;

    public j78(x88 x88Var, byte b) {
        this.a = b;
        this.b = x88Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                x88Var.getClass();
                x88Var.A3 = ((Long) obj).longValue();
                p78 p78Var = x88Var.R1;
                if (p78Var != null) {
                    p78Var.P(true);
                    x88Var.R1.O2();
                }
                x88Var.h0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    lfb lfbVar = x88Var.z0;
                    if (lfbVar != null) {
                        lfbVar.k1 = false;
                        lfbVar.U();
                        return;
                    }
                    return;
                }
                x88Var.y3 = tL_premium_boostsStatus;
                ye7.t1(x88Var.s2).H0().b(x88Var.r1, tL_premium_boostsStatus, new i45(x88Var, tL_premium_boostsStatus, (byte) 19));
                return;
        }
    }
}

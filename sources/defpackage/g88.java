package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class g88 implements ngc {
    public final byte a;
    public final t98 b;

    public g88(t98 t98Var, byte b) {
        this.a = b;
        this.b = t98Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        t98 t98Var = this.b;
        switch (b) {
            case 0:
                t98Var.getClass();
                t98Var.A3 = ((Long) obj).longValue();
                m88 m88Var = t98Var.R1;
                if (m88Var != null) {
                    m88Var.P(true);
                    t98Var.R1.K2();
                }
                t98Var.h0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    jgb jgbVar = t98Var.z0;
                    if (jgbVar != null) {
                        jgbVar.k1 = false;
                        jgbVar.U();
                        return;
                    }
                    return;
                }
                t98Var.y3 = tL_premium_boostsStatus;
                ef7.s1(t98Var.s2).G0().b(t98Var.r1, tL_premium_boostsStatus, new c55(t98Var, tL_premium_boostsStatus, (byte) 19));
                return;
        }
    }
}

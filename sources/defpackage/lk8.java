package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class lk8 implements yvc {
    public final byte a;
    public final xl8 b;

    public lk8(xl8 xl8Var, byte b) {
        this.a = b;
        this.b = xl8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xl8 xl8Var = this.b;
        switch (b) {
            case 0:
                xl8Var.getClass();
                xl8Var.o3 = ((Long) obj).longValue();
                rk8 rk8Var = xl8Var.F1;
                if (rk8Var != null) {
                    rk8Var.P(true);
                    xl8Var.F1.K2();
                }
                xl8Var.b0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    kub kubVar = xl8Var.n0;
                    if (kubVar != null) {
                        kubVar.n1 = false;
                        kubVar.U();
                        return;
                    }
                    return;
                }
                xl8Var.m3 = tL_premium_boostsStatus;
                ep7.s1(xl8Var.g2).G0().b(xl8Var.f1, tL_premium_boostsStatus, new cd5(xl8Var, tL_premium_boostsStatus, (byte) 21));
                return;
        }
    }
}

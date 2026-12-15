package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class rd8 implements xmc {
    public final byte a;
    public final ef8 b;

    public rd8(ef8 ef8Var, byte b) {
        this.a = b;
        this.b = ef8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                ef8Var.getClass();
                ef8Var.l3 = ((Long) obj).longValue();
                xd8 xd8Var = ef8Var.C1;
                if (xd8Var != null) {
                    xd8Var.Q(true);
                    ef8Var.C1.H2();
                }
                ef8Var.b0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    nmb nmbVar = ef8Var.k0;
                    if (nmbVar != null) {
                        nmbVar.k1 = false;
                        nmbVar.U();
                        return;
                    }
                    return;
                }
                ef8Var.j3 = tL_premium_boostsStatus;
                lj7.s1(ef8Var.d2).G0().b(ef8Var.c1, tL_premium_boostsStatus, new l85(ef8Var, tL_premium_boostsStatus, (byte) 21));
                return;
        }
    }
}

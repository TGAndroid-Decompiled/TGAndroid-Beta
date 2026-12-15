package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class sd8 implements zmc {
    public final byte a;
    public final ff8 b;

    public sd8(ff8 ff8Var, byte b) {
        this.a = b;
        this.b = ff8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ff8 ff8Var = this.b;
        switch (b) {
            case 0:
                ff8Var.getClass();
                ff8Var.l3 = ((Long) obj).longValue();
                yd8 yd8Var = ff8Var.C1;
                if (yd8Var != null) {
                    yd8Var.Q(true);
                    ff8Var.C1.H2();
                }
                ff8Var.b0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    qmb qmbVar = ff8Var.k0;
                    if (qmbVar != null) {
                        qmbVar.k1 = false;
                        qmbVar.U();
                        return;
                    }
                    return;
                }
                ff8Var.j3 = tL_premium_boostsStatus;
                mj7.s1(ff8Var.d2).G0().b(ff8Var.c1, tL_premium_boostsStatus, new m85(ff8Var, tL_premium_boostsStatus, (byte) 21));
                return;
        }
    }
}

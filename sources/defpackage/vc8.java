package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class vc8 implements glc {
    public final byte a;
    public final ie8 b;

    public vc8(ie8 ie8Var, byte b) {
        this.a = b;
        this.b = ie8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ie8 ie8Var = this.b;
        switch (b) {
            case 0:
                ie8Var.getClass();
                ie8Var.k3 = ((Long) obj).longValue();
                bd8 bd8Var = ie8Var.B1;
                if (bd8Var != null) {
                    bd8Var.Q(true);
                    ie8Var.B1.H2();
                }
                ie8Var.b0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    zkb zkbVar = ie8Var.j0;
                    if (zkbVar != null) {
                        zkbVar.k1 = false;
                        zkbVar.U();
                        return;
                    }
                    return;
                }
                ie8Var.i3 = tL_premium_boostsStatus;
                xi7.s1(ie8Var.c2).G0().b(ie8Var.b1, tL_premium_boostsStatus, new u75(ie8Var, tL_premium_boostsStatus, (byte) 20));
                return;
        }
    }
}

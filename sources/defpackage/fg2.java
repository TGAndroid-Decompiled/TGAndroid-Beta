package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class fg2 implements cqc {
    public final byte a;
    public final vg2 b;

    public fg2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                vg2Var.U1 = (TL_stories.TL_premium_boostsStatus) obj;
                vg2Var.T1 = true;
                vg2Var.Q0(true);
                vg2Var.S1 = false;
                return;
            default:
                fi1 fi1Var = (fi1) obj;
                if (vg2Var.getContext() != null) {
                    zv1 zv1Var = vg2Var.q1;
                    qb6 qb6Var = new qb6(22, vg2Var.a, vg2Var.H0, vg2Var.getContext(), zv1Var);
                    qb6Var.n1(fi1Var);
                    qb6Var.m1(vg2Var.U1, true);
                    qb6Var.o1(vg2Var.q1.a());
                    qb6Var.H2 = new eg2(vg2Var, (byte) 2);
                    qb6Var.show();
                    return;
                }
                return;
        }
    }
}

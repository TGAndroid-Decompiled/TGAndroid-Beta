package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class fg2 implements xmc {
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
                vg2Var.P0(true);
                vg2Var.S1 = false;
                return;
            default:
                ii1 ii1Var = (ii1) obj;
                if (vg2Var.getContext() != null) {
                    gw1 gw1Var = vg2Var.q1;
                    bb6 bb6Var = new bb6(22, vg2Var.a, vg2Var.H0, vg2Var.getContext(), gw1Var);
                    bb6Var.m1(ii1Var);
                    bb6Var.l1(vg2Var.U1, true);
                    bb6Var.n1(vg2Var.q1.a());
                    bb6Var.H2 = new eg2(vg2Var, (byte) 2);
                    bb6Var.show();
                    return;
                }
                return;
        }
    }
}

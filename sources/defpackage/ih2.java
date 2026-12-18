package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class ih2 implements yvc {
    public final byte a;
    public final yh2 b;

    public ih2(yh2 yh2Var, byte b) {
        this.a = b;
        this.b = yh2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yh2 yh2Var = this.b;
        switch (b) {
            case 0:
                yh2Var.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                yh2Var.W1 = true;
                yh2Var.P0(true);
                yh2Var.V1 = false;
                return;
            default:
                cj1 cj1Var = (cj1) obj;
                if (yh2Var.getContext() != null) {
                    zw1 zw1Var = yh2Var.t1;
                    ig6 ig6Var = new ig6(22, yh2Var.a, yh2Var.K0, yh2Var.getContext(), zw1Var);
                    ig6Var.m1(cj1Var);
                    ig6Var.l1(yh2Var.X1, true);
                    ig6Var.n1(yh2Var.t1.a());
                    ig6Var.K2 = new hh2(yh2Var, (byte) 2);
                    ig6Var.show();
                    return;
                }
                return;
        }
    }
}

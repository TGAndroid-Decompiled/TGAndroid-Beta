package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class ji2 implements cxc {
    public final byte a;
    public final aj2 b;

    public ji2(aj2 aj2Var, byte b) {
        this.a = b;
        this.b = aj2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                aj2Var.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                aj2Var.W1 = true;
                aj2Var.Q0(true);
                aj2Var.V1 = false;
                return;
            default:
                yj1 yj1Var = (yj1) obj;
                if (aj2Var.getContext() != null) {
                    wx1 wx1Var = aj2Var.t1;
                    ph6 ph6Var = new ph6(22, aj2Var.a, aj2Var.K0, aj2Var.getContext(), wx1Var);
                    ph6Var.n1(yj1Var);
                    ph6Var.m1(aj2Var.X1, true);
                    ph6Var.o1(aj2Var.t1.a());
                    ph6Var.K2 = new ii2(aj2Var, (byte) 2);
                    ph6Var.show();
                    return;
                }
                return;
        }
    }
}

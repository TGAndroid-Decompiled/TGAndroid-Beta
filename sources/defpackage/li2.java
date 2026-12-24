package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class li2 implements kyc {
    public final byte a;
    public final cj2 b;

    public li2(cj2 cj2Var, byte b) {
        this.a = b;
        this.b = cj2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cj2 cj2Var = this.b;
        switch (b) {
            case 0:
                cj2Var.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                cj2Var.W1 = true;
                cj2Var.Q0(true);
                cj2Var.V1 = false;
                return;
            default:
                ak1 ak1Var = (ak1) obj;
                if (cj2Var.getContext() != null) {
                    yx1 yx1Var = cj2Var.t1;
                    rh6 rh6Var = new rh6(22, cj2Var.a, cj2Var.K0, cj2Var.getContext(), yx1Var);
                    rh6Var.n1(ak1Var);
                    rh6Var.m1(cj2Var.X1, true);
                    rh6Var.o1(cj2Var.t1.a());
                    rh6Var.K2 = new ki2(cj2Var, (byte) 2);
                    rh6Var.show();
                    return;
                }
                return;
        }
    }
}

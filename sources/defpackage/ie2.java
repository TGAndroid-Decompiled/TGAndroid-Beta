package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class ie2 implements ngc {
    public final byte a;
    public final ye2 b;

    public ie2(ye2 ye2Var, byte b) {
        this.a = b;
        this.b = ye2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ye2 ye2Var = this.b;
        switch (b) {
            case 0:
                ye2Var.Y1 = (TL_stories.TL_premium_boostsStatus) obj;
                ye2Var.X1 = true;
                ye2Var.V0(true);
                ye2Var.W1 = false;
                return;
            default:
                yg1 yg1Var = (yg1) obj;
                if (ye2Var.getContext() != null) {
                    cv1 cv1Var = ye2Var.u1;
                    s66 s66Var = new s66(22, ye2Var.a, ye2Var.J0, ye2Var.getContext(), cv1Var);
                    s66Var.s1(yg1Var);
                    s66Var.r1(ye2Var.Y1, true);
                    s66Var.t1(ye2Var.u1.a());
                    s66Var.L2 = new he2(ye2Var, (byte) 2);
                    s66Var.show();
                    return;
                }
                return;
        }
    }
}

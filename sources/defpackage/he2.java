package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class he2 implements gfc {
    public final byte a;
    public final xe2 b;

    public he2(xe2 xe2Var, byte b) {
        this.a = b;
        this.b = xe2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xe2 xe2Var = this.b;
        switch (b) {
            case 0:
                xe2Var.Y1 = (TL_stories.TL_premium_boostsStatus) obj;
                xe2Var.X1 = true;
                xe2Var.V0(true);
                xe2Var.W1 = false;
                return;
            default:
                yg1 yg1Var = (yg1) obj;
                if (xe2Var.getContext() != null) {
                    cv1 cv1Var = xe2Var.u1;
                    o56 o56Var = new o56(22, xe2Var.a, xe2Var.J0, xe2Var.getContext(), cv1Var);
                    o56Var.s1(yg1Var);
                    o56Var.r1(xe2Var.Y1, true);
                    o56Var.t1(xe2Var.u1.a());
                    o56Var.L2 = new ge2(xe2Var, (byte) 2);
                    o56Var.show();
                    return;
                }
                return;
        }
    }
}

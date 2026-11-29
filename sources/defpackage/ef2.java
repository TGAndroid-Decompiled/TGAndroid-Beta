package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class ef2 implements rfc {
    public final byte a;
    public final uf2 b;

    public ef2(uf2 uf2Var, byte b) {
        this.a = b;
        this.b = uf2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        uf2 uf2Var = this.b;
        switch (b) {
            case 0:
                uf2Var.Y1 = (TL_stories.TL_premium_boostsStatus) obj;
                uf2Var.X1 = true;
                uf2Var.V0(true);
                uf2Var.W1 = false;
                return;
            default:
                wh1 wh1Var = (wh1) obj;
                if (uf2Var.getContext() != null) {
                    zv1 zv1Var = uf2Var.u1;
                    j66 j66Var = new j66(22, uf2Var.a, uf2Var.J0, uf2Var.getContext(), zv1Var);
                    j66Var.s1(wh1Var);
                    j66Var.r1(uf2Var.Y1, true);
                    j66Var.t1(uf2Var.u1.a());
                    j66Var.L2 = new df2(uf2Var, (byte) 2);
                    j66Var.show();
                    return;
                }
                return;
        }
    }
}

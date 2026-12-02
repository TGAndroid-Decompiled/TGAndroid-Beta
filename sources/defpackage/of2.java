package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class of2 implements qic {
    public final byte a;
    public final eg2 b;

    public of2(eg2 eg2Var, byte b) {
        this.a = b;
        this.b = eg2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        eg2 eg2Var = this.b;
        switch (b) {
            case 0:
                eg2Var.U1 = (TL_stories.TL_premium_boostsStatus) obj;
                eg2Var.T1 = true;
                eg2Var.P0(true);
                eg2Var.S1 = false;
                return;
            default:
                xh1 xh1Var = (xh1) obj;
                if (eg2Var.getContext() != null) {
                    bw1 bw1Var = eg2Var.q1;
                    j86 j86Var = new j86(22, eg2Var.a, eg2Var.H0, eg2Var.getContext(), bw1Var);
                    j86Var.m1(xh1Var);
                    j86Var.l1(eg2Var.U1, true);
                    j86Var.n1(eg2Var.q1.a());
                    j86Var.H2 = new nf2(eg2Var, (byte) 2);
                    j86Var.show();
                    return;
                }
                return;
        }
    }
}

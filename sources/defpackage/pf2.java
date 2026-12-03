package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class pf2 implements qic {
    public final byte a;
    public final fg2 b;

    public pf2(fg2 fg2Var, byte b) {
        this.a = b;
        this.b = fg2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fg2 fg2Var = this.b;
        switch (b) {
            case 0:
                fg2Var.U1 = (TL_stories.TL_premium_boostsStatus) obj;
                fg2Var.T1 = true;
                fg2Var.P0(true);
                fg2Var.S1 = false;
                return;
            default:
                yh1 yh1Var = (yh1) obj;
                if (fg2Var.getContext() != null) {
                    cw1 cw1Var = fg2Var.q1;
                    k86 k86Var = new k86(22, fg2Var.a, fg2Var.H0, fg2Var.getContext(), cw1Var);
                    k86Var.m1(yh1Var);
                    k86Var.l1(fg2Var.U1, true);
                    k86Var.n1(fg2Var.q1.a());
                    k86Var.H2 = new of2(fg2Var, (byte) 2);
                    k86Var.show();
                    return;
                }
                return;
        }
    }
}

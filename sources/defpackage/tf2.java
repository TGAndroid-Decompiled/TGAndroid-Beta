package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class tf2 implements mkc {
    public final byte a;
    public final jg2 b;

    public tf2(jg2 jg2Var, byte b) {
        this.a = b;
        this.b = jg2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jg2 jg2Var = this.b;
        switch (b) {
            case 0:
                jg2Var.U1 = (TL_stories.TL_premium_boostsStatus) obj;
                jg2Var.T1 = true;
                jg2Var.P0(true);
                jg2Var.S1 = false;
                return;
            default:
                di1 di1Var = (di1) obj;
                if (jg2Var.getContext() != null) {
                    gw1 gw1Var = jg2Var.q1;
                    z86 z86Var = new z86(22, jg2Var.a, jg2Var.H0, jg2Var.getContext(), gw1Var);
                    z86Var.m1(di1Var);
                    z86Var.l1(jg2Var.U1, true);
                    z86Var.n1(jg2Var.q1.a());
                    z86Var.H2 = new sf2(jg2Var, (byte) 2);
                    z86Var.show();
                    return;
                }
                return;
        }
    }
}

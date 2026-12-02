package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class aa8 implements qic {
    public final byte a;
    public final ob8 b;

    public aa8(ob8 ob8Var, byte b) {
        this.a = b;
        this.b = ob8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                ob8Var.getClass();
                ob8Var.E3 = ((Long) obj).longValue();
                ga8 ga8Var = ob8Var.V1;
                if (ga8Var != null) {
                    ga8Var.Q(true);
                    ob8Var.V1.J2();
                }
                ob8Var.j0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    hib hibVar = ob8Var.D0;
                    if (hibVar != null) {
                        hibVar.k1 = false;
                        hibVar.U();
                        return;
                    }
                    return;
                }
                ob8Var.C3 = tL_premium_boostsStatus;
                zg7.s1(ob8Var.w2).G0().b(ob8Var.v1, tL_premium_boostsStatus, new u65(ob8Var, tL_premium_boostsStatus, (byte) 19));
                return;
        }
    }
}

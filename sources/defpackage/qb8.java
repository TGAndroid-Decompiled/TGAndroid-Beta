package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class qb8 implements mkc {
    public final byte a;
    public final dd8 b;

    public qb8(dd8 dd8Var, byte b) {
        this.a = b;
        this.b = dd8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dd8 dd8Var = this.b;
        switch (b) {
            case 0:
                dd8Var.getClass();
                dd8Var.k3 = ((Long) obj).longValue();
                wb8 wb8Var = dd8Var.B1;
                if (wb8Var != null) {
                    wb8Var.Q(true);
                    dd8Var.B1.H2();
                }
                dd8Var.b0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    dkb dkbVar = dd8Var.j0;
                    if (dkbVar != null) {
                        dkbVar.k1 = false;
                        dkbVar.U();
                        return;
                    }
                    return;
                }
                dd8Var.i3 = tL_premium_boostsStatus;
                qh7.s1(dd8Var.c2).G0().b(dd8Var.b1, tL_premium_boostsStatus, new j75(dd8Var, tL_premium_boostsStatus, (byte) 19));
                return;
        }
    }
}

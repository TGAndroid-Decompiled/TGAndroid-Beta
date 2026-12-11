package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class mc8 implements xkc {
    public final byte a;
    public final zd8 b;

    public mc8(zd8 zd8Var, byte b) {
        this.a = b;
        this.b = zd8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zd8 zd8Var = this.b;
        switch (b) {
            case 0:
                zd8Var.getClass();
                zd8Var.k3 = ((Long) obj).longValue();
                sc8 sc8Var = zd8Var.B1;
                if (sc8Var != null) {
                    sc8Var.Q(true);
                    zd8Var.B1.I2();
                }
                zd8Var.b0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    ukb ukbVar = zd8Var.j0;
                    if (ukbVar != null) {
                        ukbVar.k1 = false;
                        ukbVar.U();
                        return;
                    }
                    return;
                }
                zd8Var.i3 = tL_premium_boostsStatus;
                li7.s1(zd8Var.c2).G0().b(zd8Var.b1, tL_premium_boostsStatus, new t75(zd8Var, tL_premium_boostsStatus, (byte) 21));
                return;
        }
    }
}

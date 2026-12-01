package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class g98 implements phc {
    public final byte a;
    public final ua8 b;

    public g98(ua8 ua8Var, byte b) {
        this.a = b;
        this.b = ua8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ua8 ua8Var = this.b;
        switch (b) {
            case 0:
                ua8Var.getClass();
                ua8Var.A3 = ((Long) obj).longValue();
                m98 m98Var = ua8Var.R1;
                if (m98Var != null) {
                    m98Var.Q(true);
                    ua8Var.R1.J2();
                }
                ua8Var.h0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    khb khbVar = ua8Var.z0;
                    if (khbVar != null) {
                        khbVar.k1 = false;
                        khbVar.U();
                        return;
                    }
                    return;
                }
                ua8Var.y3 = tL_premium_boostsStatus;
                fg7.s1(ua8Var.s2).G0().b(ua8Var.r1, tL_premium_boostsStatus, new z55(ua8Var, tL_premium_boostsStatus, (byte) 19));
                return;
        }
    }
}

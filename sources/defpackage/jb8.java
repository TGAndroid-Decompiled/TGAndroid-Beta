package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class jb8 implements fkc {
    public final byte a;
    public final wc8 b;

    public jb8(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                wc8Var.getClass();
                wc8Var.E3 = ((Long) obj).longValue();
                pb8 pb8Var = wc8Var.V1;
                if (pb8Var != null) {
                    pb8Var.Q(true);
                    wc8Var.V1.H2();
                }
                wc8Var.j0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    ujb ujbVar = wc8Var.D0;
                    if (ujbVar != null) {
                        ujbVar.k1 = false;
                        ujbVar.U();
                        return;
                    }
                    return;
                }
                wc8Var.C3 = tL_premium_boostsStatus;
                kh7.s1(wc8Var.w2).G0().b(wc8Var.v1, tL_premium_boostsStatus, new d75(wc8Var, tL_premium_boostsStatus, (byte) 19));
                return;
        }
    }
}

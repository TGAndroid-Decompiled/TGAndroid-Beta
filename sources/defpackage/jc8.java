package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class jc8 implements zmc {
    public final byte a;
    public final kc8 b;

    public jc8(kc8 kc8Var, byte b) {
        this.a = b;
        this.b = kc8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_stars.StarGift starGift;
        int i;
        rc8 rc8Var;
        wc8 wc8Var;
        rc8 rc8Var2;
        byte b = this.a;
        kc8 kc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rc8 rc8Var3 = kc8Var.e;
                if (num.intValue() == 0) {
                    starGift = null;
                } else {
                    starGift = (TL_stars.StarGift) rc8Var3.N.get(num);
                }
                rc8Var3.L = starGift;
                yc8 yc8Var = rc8Var3.q0;
                yl9 yl9Var = rc8Var3.K;
                if (starGift == null) {
                    if (yl9Var != null) {
                        yl9Var.i();
                        rc8Var3.K = null;
                    }
                } else if (yl9Var == null || !yl9Var.k(starGift.id)) {
                    i = ((e) yc8Var).currentAccount;
                    yl9 yl9Var2 = new yl9(i, rc8Var3.L.id, new jc8(kc8Var, (byte) 2));
                    yl9Var2.w = true;
                    rc8Var3.K = yl9Var2;
                    yl9Var2.q(false);
                }
                rc8Var3.e();
                if (yc8Var.J.getCurrentPosition() == 1) {
                    rc8Var = yc8Var.n;
                } else {
                    rc8Var = yc8Var.h;
                }
                rc8Var.d();
                return;
            case 1:
                rc8 rc8Var4 = kc8Var.e;
                rc8Var4.h = ((Integer) obj).intValue();
                rc8Var4.r = null;
                rc8Var4.s = null;
                rc8Var4.J = null;
                rc8Var4.j(true);
                rc8Var4.i();
                rc8Var4.f(true);
                qc8 qc8Var = rc8Var4.E;
                if (qc8Var != null) {
                    qc8Var.invalidate();
                }
                yc8 yc8Var2 = rc8Var4.q0;
                rc8 rc8Var5 = yc8Var2.n;
                if (rc8Var5 != null && (wc8Var = rc8Var5.a) != null && (rc8Var2 = yc8Var2.h) != null) {
                    wc8Var.a(rc8Var2.h);
                    return;
                }
                return;
            default:
                Boolean bool = (Boolean) obj;
                kc8Var.e.d();
                return;
        }
    }
}

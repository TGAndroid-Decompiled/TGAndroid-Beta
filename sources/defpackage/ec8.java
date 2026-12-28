package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class ec8 implements d8f {
    public final byte a;
    public final fc8 b;

    public ec8(fc8 fc8Var, byte b) {
        this.a = b;
        this.b = fc8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_stars.StarGift starGift;
        int i;
        mc8 mc8Var;
        rc8 rc8Var;
        mc8 mc8Var2;
        byte b = this.a;
        fc8 fc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                mc8 mc8Var3 = fc8Var.e;
                if (num.intValue() == 0) {
                    starGift = null;
                } else {
                    starGift = (TL_stars.StarGift) mc8Var3.Q.get(num);
                }
                mc8Var3.O = starGift;
                uc8 uc8Var = mc8Var3.t0;
                dl9 dl9Var = mc8Var3.N;
                if (starGift == null) {
                    if (dl9Var != null) {
                        dl9Var.i();
                        mc8Var3.N = null;
                    }
                } else if (dl9Var == null || !dl9Var.k(starGift.id)) {
                    i = ((e) uc8Var).currentAccount;
                    dl9 dl9Var2 = new dl9(i, mc8Var3.O.id, new ec8(fc8Var, (byte) 2));
                    dl9Var2.x = true;
                    mc8Var3.N = dl9Var2;
                    dl9Var2.q(false);
                }
                mc8Var3.e();
                if (uc8Var.M.getCurrentPosition() == 1) {
                    mc8Var = uc8Var.n;
                } else {
                    mc8Var = uc8Var.h;
                }
                mc8Var.d();
                return;
            case 1:
                mc8 mc8Var4 = fc8Var.e;
                mc8Var4.h = ((Integer) obj).intValue();
                mc8Var4.r = null;
                mc8Var4.s = null;
                mc8Var4.M = null;
                mc8Var4.j(true);
                mc8Var4.i();
                mc8Var4.f(true);
                lc8 lc8Var = mc8Var4.H;
                if (lc8Var != null) {
                    lc8Var.invalidate();
                }
                uc8 uc8Var2 = mc8Var4.t0;
                mc8 mc8Var5 = uc8Var2.n;
                if (mc8Var5 != null && (rc8Var = mc8Var5.a) != null && (mc8Var2 = uc8Var2.h) != null) {
                    rc8Var.a(mc8Var2.h);
                    return;
                }
                return;
            default:
                Boolean bool = (Boolean) obj;
                fc8Var.e.d();
                return;
        }
    }
}

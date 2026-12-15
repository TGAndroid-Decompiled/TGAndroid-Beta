package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class fc8 implements qmc {
    public final byte a;
    public final gc8 b;

    public fc8(gc8 gc8Var, byte b) {
        this.a = b;
        this.b = gc8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_stars.StarGift starGift;
        int i;
        nc8 nc8Var;
        sc8 sc8Var;
        nc8 nc8Var2;
        byte b = this.a;
        gc8 gc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                nc8 nc8Var3 = gc8Var.e;
                if (num.intValue() == 0) {
                    starGift = null;
                } else {
                    starGift = (TL_stars.StarGift) nc8Var3.N.get(num);
                }
                nc8Var3.L = starGift;
                uc8 uc8Var = nc8Var3.q0;
                ul9 ul9Var = nc8Var3.K;
                if (starGift == null) {
                    if (ul9Var != null) {
                        ul9Var.i();
                        nc8Var3.K = null;
                    }
                } else if (ul9Var == null || !ul9Var.k(starGift.id)) {
                    i = ((e) uc8Var).currentAccount;
                    ul9 ul9Var2 = new ul9(i, nc8Var3.L.id, new fc8(gc8Var, (byte) 2));
                    ul9Var2.w = true;
                    nc8Var3.K = ul9Var2;
                    ul9Var2.q(false);
                }
                nc8Var3.e();
                if (uc8Var.J.getCurrentPosition() == 1) {
                    nc8Var = uc8Var.n;
                } else {
                    nc8Var = uc8Var.h;
                }
                nc8Var.d();
                return;
            case 1:
                nc8 nc8Var4 = gc8Var.e;
                nc8Var4.h = ((Integer) obj).intValue();
                nc8Var4.r = null;
                nc8Var4.s = null;
                nc8Var4.J = null;
                nc8Var4.j(true);
                nc8Var4.i();
                nc8Var4.f(true);
                mc8 mc8Var = nc8Var4.E;
                if (mc8Var != null) {
                    mc8Var.invalidate();
                }
                uc8 uc8Var2 = nc8Var4.q0;
                nc8 nc8Var5 = uc8Var2.n;
                if (nc8Var5 != null && (sc8Var = nc8Var5.a) != null && (nc8Var2 = uc8Var2.h) != null) {
                    sc8Var.a(nc8Var2.h);
                    return;
                }
                return;
            default:
                Boolean bool = (Boolean) obj;
                gc8Var.e.d();
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class jk8 implements qhe {
    public final byte a;
    public final kk8 b;

    public jk8(kk8 kk8Var, byte b) {
        this.a = b;
        this.b = kk8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_stars.StarGift starGift;
        int i;
        rk8 rk8Var;
        wk8 wk8Var;
        rk8 rk8Var2;
        byte b = this.a;
        kk8 kk8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rk8 rk8Var3 = kk8Var.e;
                if (num.intValue() == 0) {
                    starGift = null;
                } else {
                    starGift = (TL_stars.StarGift) rk8Var3.Q.get(num);
                }
                rk8Var3.O = starGift;
                yk8 yk8Var = rk8Var3.t0;
                ju9 ju9Var = rk8Var3.N;
                if (starGift == null) {
                    if (ju9Var != null) {
                        ju9Var.i();
                        rk8Var3.N = null;
                    }
                } else if (ju9Var == null || !ju9Var.k(starGift.id)) {
                    i = ((e) yk8Var).currentAccount;
                    ju9 ju9Var2 = new ju9(i, rk8Var3.O.id, new jk8(kk8Var, (byte) 2));
                    ju9Var2.x = true;
                    rk8Var3.N = ju9Var2;
                    ju9Var2.q(false);
                }
                rk8Var3.e();
                if (yk8Var.M.getCurrentPosition() == 1) {
                    rk8Var = yk8Var.n;
                } else {
                    rk8Var = yk8Var.h;
                }
                rk8Var.d();
                return;
            case 1:
                rk8 rk8Var4 = kk8Var.e;
                rk8Var4.h = ((Integer) obj).intValue();
                rk8Var4.r = null;
                rk8Var4.s = null;
                rk8Var4.M = null;
                rk8Var4.j(true);
                rk8Var4.i();
                rk8Var4.f(true);
                qk8 qk8Var = rk8Var4.H;
                if (qk8Var != null) {
                    qk8Var.invalidate();
                }
                yk8 yk8Var2 = rk8Var4.t0;
                rk8 rk8Var5 = yk8Var2.n;
                if (rk8Var5 != null && (wk8Var = rk8Var5.a) != null && (rk8Var2 = yk8Var2.h) != null) {
                    wk8Var.a(rk8Var2.h);
                    return;
                }
                return;
            default:
                Boolean bool = (Boolean) obj;
                kk8Var.e.d();
                return;
        }
    }
}

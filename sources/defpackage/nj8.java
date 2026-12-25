package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class nj8 implements cxc {
    public final byte a;
    public final oj8 b;

    public nj8(oj8 oj8Var, byte b) {
        this.a = b;
        this.b = oj8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_stars.StarGift starGift;
        int i;
        vj8 vj8Var;
        ak8 ak8Var;
        vj8 vj8Var2;
        byte b = this.a;
        oj8 oj8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                vj8 vj8Var3 = oj8Var.e;
                if (num.intValue() == 0) {
                    starGift = null;
                } else {
                    starGift = (TL_stars.StarGift) vj8Var3.Q.get(num);
                }
                vj8Var3.O = starGift;
                ck8 ck8Var = vj8Var3.t0;
                ot9 ot9Var = vj8Var3.N;
                if (starGift == null) {
                    if (ot9Var != null) {
                        ot9Var.i();
                        vj8Var3.N = null;
                    }
                } else if (ot9Var == null || !ot9Var.k(starGift.id)) {
                    i = ((e) ck8Var).currentAccount;
                    ot9 ot9Var2 = new ot9(i, vj8Var3.O.id, new nj8(oj8Var, (byte) 2));
                    ot9Var2.x = true;
                    vj8Var3.N = ot9Var2;
                    ot9Var2.q(false);
                }
                vj8Var3.e();
                if (ck8Var.M.getCurrentPosition() == 1) {
                    vj8Var = ck8Var.n;
                } else {
                    vj8Var = ck8Var.h;
                }
                vj8Var.d();
                return;
            case 1:
                vj8 vj8Var4 = oj8Var.e;
                vj8Var4.h = ((Integer) obj).intValue();
                vj8Var4.r = null;
                vj8Var4.s = null;
                vj8Var4.M = null;
                vj8Var4.j(true);
                vj8Var4.i();
                vj8Var4.f(true);
                uj8 uj8Var = vj8Var4.H;
                if (uj8Var != null) {
                    uj8Var.invalidate();
                }
                ck8 ck8Var2 = vj8Var4.t0;
                vj8 vj8Var5 = ck8Var2.n;
                if (vj8Var5 != null && (ak8Var = vj8Var5.a) != null && (vj8Var2 = ck8Var2.h) != null) {
                    ak8Var.a(vj8Var2.h);
                    return;
                }
                return;
            default:
                Boolean bool = (Boolean) obj;
                oj8Var.e.d();
                return;
        }
    }
}

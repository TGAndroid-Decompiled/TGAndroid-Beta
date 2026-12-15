package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class lc8 implements cnc {
    public final byte a;
    public final mc8 b;

    public lc8(mc8 mc8Var, byte b) {
        this.a = b;
        this.b = mc8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_stars.StarGift starGift;
        int i;
        tc8 tc8Var;
        yc8 yc8Var;
        tc8 tc8Var2;
        byte b = this.a;
        mc8 mc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                tc8 tc8Var3 = mc8Var.e;
                if (num.intValue() == 0) {
                    starGift = null;
                } else {
                    starGift = (TL_stars.StarGift) tc8Var3.N.get(num);
                }
                tc8Var3.L = starGift;
                ad8 ad8Var = tc8Var3.q0;
                am9 am9Var = tc8Var3.K;
                if (starGift == null) {
                    if (am9Var != null) {
                        am9Var.i();
                        tc8Var3.K = null;
                    }
                } else if (am9Var == null || !am9Var.k(starGift.id)) {
                    i = ((e) ad8Var).currentAccount;
                    am9 am9Var2 = new am9(i, tc8Var3.L.id, new lc8(mc8Var, (byte) 2));
                    am9Var2.w = true;
                    tc8Var3.K = am9Var2;
                    am9Var2.q(false);
                }
                tc8Var3.e();
                if (ad8Var.J.getCurrentPosition() == 1) {
                    tc8Var = ad8Var.n;
                } else {
                    tc8Var = ad8Var.h;
                }
                tc8Var.d();
                return;
            case 1:
                tc8 tc8Var4 = mc8Var.e;
                tc8Var4.h = ((Integer) obj).intValue();
                tc8Var4.r = null;
                tc8Var4.s = null;
                tc8Var4.J = null;
                tc8Var4.j(true);
                tc8Var4.i();
                tc8Var4.f(true);
                sc8 sc8Var = tc8Var4.E;
                if (sc8Var != null) {
                    sc8Var.invalidate();
                }
                ad8 ad8Var2 = tc8Var4.q0;
                tc8 tc8Var5 = ad8Var2.n;
                if (tc8Var5 != null && (yc8Var = tc8Var5.a) != null && (tc8Var2 = ad8Var2.h) != null) {
                    yc8Var.a(tc8Var2.h);
                    return;
                }
                return;
            default:
                Boolean bool = (Boolean) obj;
                mc8Var.e.d();
                return;
        }
    }
}

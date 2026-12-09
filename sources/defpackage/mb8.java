package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class mb8 implements glc {
    public final byte a;
    public final nb8 b;

    public mb8(nb8 nb8Var, byte b) {
        this.a = b;
        this.b = nb8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_stars.StarGift starGift;
        int i;
        ub8 ub8Var;
        zb8 zb8Var;
        ub8 ub8Var2;
        byte b = this.a;
        nb8 nb8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                ub8 ub8Var3 = nb8Var.e;
                if (num.intValue() == 0) {
                    starGift = null;
                } else {
                    starGift = (TL_stars.StarGift) ub8Var3.N.get(num);
                }
                ub8Var3.L = starGift;
                bc8 bc8Var = ub8Var3.q0;
                al9 al9Var = ub8Var3.K;
                if (starGift == null) {
                    if (al9Var != null) {
                        al9Var.i();
                        ub8Var3.K = null;
                    }
                } else if (al9Var == null || !al9Var.k(starGift.id)) {
                    i = ((e) bc8Var).currentAccount;
                    al9 al9Var2 = new al9(i, ub8Var3.L.id, new mb8(nb8Var, (byte) 2));
                    al9Var2.x = true;
                    ub8Var3.K = al9Var2;
                    al9Var2.r(false);
                }
                ub8Var3.e();
                if (bc8Var.J.getCurrentPosition() == 1) {
                    ub8Var = bc8Var.n;
                } else {
                    ub8Var = bc8Var.h;
                }
                ub8Var.d();
                return;
            case 1:
                ub8 ub8Var4 = nb8Var.e;
                ub8Var4.h = ((Integer) obj).intValue();
                ub8Var4.r = null;
                ub8Var4.s = null;
                ub8Var4.J = null;
                ub8Var4.j(true);
                ub8Var4.i();
                ub8Var4.f(true);
                tb8 tb8Var = ub8Var4.E;
                if (tb8Var != null) {
                    tb8Var.invalidate();
                }
                bc8 bc8Var2 = ub8Var4.q0;
                ub8 ub8Var5 = bc8Var2.n;
                if (ub8Var5 != null && (zb8Var = ub8Var5.a) != null && (ub8Var2 = bc8Var2.h) != null) {
                    zb8Var.a(ub8Var2.h);
                    return;
                }
                return;
            default:
                Boolean bool = (Boolean) obj;
                nb8Var.e.d();
                return;
        }
    }
}

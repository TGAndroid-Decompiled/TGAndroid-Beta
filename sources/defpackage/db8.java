package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class db8 implements xkc {
    public final byte a;
    public final eb8 b;

    public db8(eb8 eb8Var, byte b) {
        this.a = b;
        this.b = eb8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_stars.StarGift starGift;
        int i;
        lb8 lb8Var;
        qb8 qb8Var;
        lb8 lb8Var2;
        byte b = this.a;
        eb8 eb8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                lb8 lb8Var3 = eb8Var.e;
                if (num.intValue() == 0) {
                    starGift = null;
                } else {
                    starGift = (TL_stars.StarGift) lb8Var3.N.get(num);
                }
                lb8Var3.L = starGift;
                sb8 sb8Var = lb8Var3.q0;
                sk9 sk9Var = lb8Var3.K;
                if (starGift == null) {
                    if (sk9Var != null) {
                        sk9Var.i();
                        lb8Var3.K = null;
                    }
                } else if (sk9Var == null || !sk9Var.k(starGift.id)) {
                    i = ((e) sb8Var).currentAccount;
                    sk9 sk9Var2 = new sk9(i, lb8Var3.L.id, new db8(eb8Var, (byte) 2));
                    sk9Var2.w = true;
                    lb8Var3.K = sk9Var2;
                    sk9Var2.p(false);
                }
                lb8Var3.e();
                if (sb8Var.J.getCurrentPosition() == 1) {
                    lb8Var = sb8Var.n;
                } else {
                    lb8Var = sb8Var.h;
                }
                lb8Var.d();
                return;
            case 1:
                lb8 lb8Var4 = eb8Var.e;
                lb8Var4.h = ((Integer) obj).intValue();
                lb8Var4.r = null;
                lb8Var4.s = null;
                lb8Var4.J = null;
                lb8Var4.j(true);
                lb8Var4.i();
                lb8Var4.f(true);
                kb8 kb8Var = lb8Var4.E;
                if (kb8Var != null) {
                    kb8Var.invalidate();
                }
                sb8 sb8Var2 = lb8Var4.q0;
                lb8 lb8Var5 = sb8Var2.n;
                if (lb8Var5 != null && (qb8Var = lb8Var5.a) != null && (lb8Var2 = sb8Var2.h) != null) {
                    qb8Var.a(lb8Var2.h);
                    return;
                }
                return;
            default:
                Boolean bool = (Boolean) obj;
                eb8Var.e.d();
                return;
        }
    }
}

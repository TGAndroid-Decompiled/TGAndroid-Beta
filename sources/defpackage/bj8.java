package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class bj8 implements yvc {
    public final byte a;
    public final cj8 b;

    public bj8(cj8 cj8Var, byte b) {
        this.a = b;
        this.b = cj8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_stars.StarGift starGift;
        int i;
        jj8 jj8Var;
        oj8 oj8Var;
        jj8 jj8Var2;
        byte b = this.a;
        cj8 cj8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                jj8 jj8Var3 = cj8Var.e;
                if (num.intValue() == 0) {
                    starGift = null;
                } else {
                    starGift = (TL_stars.StarGift) jj8Var3.Q.get(num);
                }
                jj8Var3.O = starGift;
                qj8 qj8Var = jj8Var3.t0;
                ys9 ys9Var = jj8Var3.N;
                if (starGift == null) {
                    if (ys9Var != null) {
                        ys9Var.i();
                        jj8Var3.N = null;
                    }
                } else if (ys9Var == null || !ys9Var.k(starGift.id)) {
                    i = ((e) qj8Var).currentAccount;
                    ys9 ys9Var2 = new ys9(i, jj8Var3.O.id, new bj8(cj8Var, (byte) 2));
                    ys9Var2.x = true;
                    jj8Var3.N = ys9Var2;
                    ys9Var2.q(false);
                }
                jj8Var3.e();
                if (qj8Var.M.getCurrentPosition() == 1) {
                    jj8Var = qj8Var.n;
                } else {
                    jj8Var = qj8Var.h;
                }
                jj8Var.d();
                return;
            case 1:
                jj8 jj8Var4 = cj8Var.e;
                jj8Var4.h = ((Integer) obj).intValue();
                jj8Var4.r = null;
                jj8Var4.s = null;
                jj8Var4.M = null;
                jj8Var4.j(true);
                jj8Var4.i();
                jj8Var4.f(true);
                ij8 ij8Var = jj8Var4.H;
                if (ij8Var != null) {
                    ij8Var.invalidate();
                }
                qj8 qj8Var2 = jj8Var4.t0;
                jj8 jj8Var5 = qj8Var2.n;
                if (jj8Var5 != null && (oj8Var = jj8Var5.a) != null && (jj8Var2 = qj8Var2.h) != null) {
                    oj8Var.a(jj8Var2.h);
                    return;
                }
                return;
            default:
                Boolean bool = (Boolean) obj;
                cj8Var.e.d();
                return;
        }
    }
}

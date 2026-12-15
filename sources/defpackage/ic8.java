package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class ic8 implements xmc {
    public final byte a;
    public final jc8 b;

    public ic8(jc8 jc8Var, byte b) {
        this.a = b;
        this.b = jc8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_stars.StarGift starGift;
        int i;
        qc8 qc8Var;
        vc8 vc8Var;
        qc8 qc8Var2;
        byte b = this.a;
        jc8 jc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                qc8 qc8Var3 = jc8Var.e;
                if (num.intValue() == 0) {
                    starGift = null;
                } else {
                    starGift = (TL_stars.StarGift) qc8Var3.N.get(num);
                }
                qc8Var3.L = starGift;
                xc8 xc8Var = qc8Var3.q0;
                xl9 xl9Var = qc8Var3.K;
                if (starGift == null) {
                    if (xl9Var != null) {
                        xl9Var.i();
                        qc8Var3.K = null;
                    }
                } else if (xl9Var == null || !xl9Var.k(starGift.id)) {
                    i = ((e) xc8Var).currentAccount;
                    xl9 xl9Var2 = new xl9(i, qc8Var3.L.id, new ic8(jc8Var, (byte) 2));
                    xl9Var2.w = true;
                    qc8Var3.K = xl9Var2;
                    xl9Var2.q(false);
                }
                qc8Var3.e();
                if (xc8Var.J.getCurrentPosition() == 1) {
                    qc8Var = xc8Var.n;
                } else {
                    qc8Var = xc8Var.h;
                }
                qc8Var.d();
                return;
            case 1:
                qc8 qc8Var4 = jc8Var.e;
                qc8Var4.h = ((Integer) obj).intValue();
                qc8Var4.r = null;
                qc8Var4.s = null;
                qc8Var4.J = null;
                qc8Var4.j(true);
                qc8Var4.i();
                qc8Var4.f(true);
                pc8 pc8Var = qc8Var4.E;
                if (pc8Var != null) {
                    pc8Var.invalidate();
                }
                xc8 xc8Var2 = qc8Var4.q0;
                qc8 qc8Var5 = xc8Var2.n;
                if (qc8Var5 != null && (vc8Var = qc8Var5.a) != null && (qc8Var2 = xc8Var2.h) != null) {
                    vc8Var.a(qc8Var2.h);
                    return;
                }
                return;
            default:
                Boolean bool = (Boolean) obj;
                jc8Var.e.d();
                return;
        }
    }
}

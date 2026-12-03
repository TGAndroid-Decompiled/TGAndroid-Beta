package defpackage;

import sun.misc.Unsafe;
public class ez5 extends qz5 {
    public final boolean d;

    public ez5() {
        super(true);
        oi2 oi2Var;
        oi2 oi2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = rx.a;
        long j = qz5.a;
        ni2 ni2Var = (ni2) unsafe.getObjectVolatile(this, j);
        if (ni2Var instanceof oi2) {
            oi2Var = (oi2) ni2Var;
        } else {
            oi2Var = null;
        }
        if (oi2Var != null) {
            qz5 j2 = oi2Var.j();
            while (!j2.s()) {
                ni2 ni2Var2 = (ni2) rx.a.getObjectVolatile(j2, j);
                if (ni2Var2 instanceof oi2) {
                    oi2Var2 = (oi2) ni2Var2;
                } else {
                    oi2Var2 = null;
                }
                if (oi2Var2 != null) {
                    j2 = oi2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override
    public final boolean s() {
        return this.d;
    }

    @Override
    public final boolean t() {
        return true;
    }
}

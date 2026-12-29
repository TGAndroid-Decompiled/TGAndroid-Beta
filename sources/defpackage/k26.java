package defpackage;

import sun.misc.Unsafe;
public class k26 extends w26 {
    public final boolean d;

    public k26() {
        super(true);
        ti2 ti2Var;
        ti2 ti2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = ny.a;
        long j = w26.a;
        si2 si2Var = (si2) unsafe.getObjectVolatile(this, j);
        if (si2Var instanceof ti2) {
            ti2Var = (ti2) si2Var;
        } else {
            ti2Var = null;
        }
        if (ti2Var != null) {
            w26 j2 = ti2Var.j();
            while (!j2.s()) {
                si2 si2Var2 = (si2) ny.a.getObjectVolatile(j2, j);
                if (si2Var2 instanceof ti2) {
                    ti2Var2 = (ti2) si2Var2;
                } else {
                    ti2Var2 = null;
                }
                if (ti2Var2 != null) {
                    j2 = ti2Var2.j();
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

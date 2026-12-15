package defpackage;

import sun.misc.Unsafe;
public class u16 extends g26 {
    public final boolean d;

    public u16() {
        super(true);
        ij2 ij2Var;
        ij2 ij2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = cy.a;
        long j = g26.a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile(this, j);
        if (hj2Var instanceof ij2) {
            ij2Var = (ij2) hj2Var;
        } else {
            ij2Var = null;
        }
        if (ij2Var != null) {
            g26 j2 = ij2Var.j();
            while (!j2.s()) {
                hj2 hj2Var2 = (hj2) cy.a.getObjectVolatile(j2, j);
                if (hj2Var2 instanceof ij2) {
                    ij2Var2 = (ij2) hj2Var2;
                } else {
                    ij2Var2 = null;
                }
                if (ij2Var2 != null) {
                    j2 = ij2Var2.j();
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

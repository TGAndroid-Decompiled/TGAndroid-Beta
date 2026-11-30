package defpackage;

import sun.misc.Unsafe;
public class kx5 extends wx5 {
    public final boolean d;

    public kx5() {
        super(true);
        hh2 hh2Var;
        hh2 hh2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = ex.a;
        long j = wx5.a;
        gh2 gh2Var = (gh2) unsafe.getObjectVolatile(this, j);
        if (gh2Var instanceof hh2) {
            hh2Var = (hh2) gh2Var;
        } else {
            hh2Var = null;
        }
        if (hh2Var != null) {
            wx5 j2 = hh2Var.j();
            while (!j2.s()) {
                gh2 gh2Var2 = (gh2) ex.a.getObjectVolatile(j2, j);
                if (gh2Var2 instanceof hh2) {
                    hh2Var2 = (hh2) gh2Var2;
                } else {
                    hh2Var2 = null;
                }
                if (hh2Var2 != null) {
                    j2 = hh2Var2.j();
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

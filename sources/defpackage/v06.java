package defpackage;

import sun.misc.Unsafe;
public class v06 extends h16 {
    public final boolean d;

    public v06() {
        super(true);
        wi2 wi2Var;
        wi2 wi2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = ay.a;
        long j = h16.a;
        vi2 vi2Var = (vi2) unsafe.getObjectVolatile(this, j);
        if (vi2Var instanceof wi2) {
            wi2Var = (wi2) vi2Var;
        } else {
            wi2Var = null;
        }
        if (wi2Var != null) {
            h16 j2 = wi2Var.j();
            while (!j2.s()) {
                vi2 vi2Var2 = (vi2) ay.a.getObjectVolatile(j2, j);
                if (vi2Var2 instanceof wi2) {
                    wi2Var2 = (wi2) vi2Var2;
                } else {
                    wi2Var2 = null;
                }
                if (wi2Var2 != null) {
                    j2 = wi2Var2.j();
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

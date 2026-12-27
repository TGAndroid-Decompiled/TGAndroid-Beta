package defpackage;

import sun.misc.Unsafe;
public class b86 extends n86 {
    public final boolean d;

    public b86() {
        super(true);
        fl2 fl2Var;
        fl2 fl2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = cz.a;
        long j = n86.a;
        el2 el2Var = (el2) unsafe.getObjectVolatile(this, j);
        if (el2Var instanceof fl2) {
            fl2Var = (fl2) el2Var;
        } else {
            fl2Var = null;
        }
        if (fl2Var != null) {
            n86 j2 = fl2Var.j();
            while (!j2.s()) {
                el2 el2Var2 = (el2) cz.a.getObjectVolatile(j2, j);
                if (el2Var2 instanceof fl2) {
                    fl2Var2 = (fl2) el2Var2;
                } else {
                    fl2Var2 = null;
                }
                if (fl2Var2 != null) {
                    j2 = fl2Var2.j();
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

package defpackage;

import sun.misc.Unsafe;
public class b76 extends n76 {
    public final boolean d;

    public b76() {
        super(true);
        lk2 lk2Var;
        lk2 lk2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = ey.a;
        long j = n76.a;
        kk2 kk2Var = (kk2) unsafe.getObjectVolatile(this, j);
        if (kk2Var instanceof lk2) {
            lk2Var = (lk2) kk2Var;
        } else {
            lk2Var = null;
        }
        if (lk2Var != null) {
            n76 j2 = lk2Var.j();
            while (!j2.s()) {
                kk2 kk2Var2 = (kk2) ey.a.getObjectVolatile(j2, j);
                if (kk2Var2 instanceof lk2) {
                    lk2Var2 = (lk2) kk2Var2;
                } else {
                    lk2Var2 = null;
                }
                if (lk2Var2 != null) {
                    j2 = lk2Var2.j();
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

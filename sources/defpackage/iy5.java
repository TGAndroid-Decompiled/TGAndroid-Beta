package defpackage;

import sun.misc.Unsafe;
public class iy5 extends uy5 {
    public final boolean d;

    public iy5() {
        super(true);
        ai2 ai2Var;
        ai2 ai2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = dx.a;
        long j = uy5.a;
        zh2 zh2Var = (zh2) unsafe.getObjectVolatile(this, j);
        if (zh2Var instanceof ai2) {
            ai2Var = (ai2) zh2Var;
        } else {
            ai2Var = null;
        }
        if (ai2Var != null) {
            uy5 j2 = ai2Var.j();
            while (!j2.s()) {
                zh2 zh2Var2 = (zh2) dx.a.getObjectVolatile(j2, j);
                if (zh2Var2 instanceof ai2) {
                    ai2Var2 = (ai2) zh2Var2;
                } else {
                    ai2Var2 = null;
                }
                if (ai2Var2 != null) {
                    j2 = ai2Var2.j();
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

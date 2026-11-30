package defpackage;

import sun.misc.Unsafe;
public class hw5 extends tw5 {
    public final boolean d;

    public hw5() {
        super(true);
        gh2 gh2Var;
        gh2 gh2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = ex.a;
        long j = tw5.a;
        fh2 fh2Var = (fh2) unsafe.getObjectVolatile(this, j);
        if (fh2Var instanceof gh2) {
            gh2Var = (gh2) fh2Var;
        } else {
            gh2Var = null;
        }
        if (gh2Var != null) {
            tw5 j2 = gh2Var.j();
            while (!j2.s()) {
                fh2 fh2Var2 = (fh2) ex.a.getObjectVolatile(j2, j);
                if (fh2Var2 instanceof gh2) {
                    gh2Var2 = (gh2) fh2Var2;
                } else {
                    gh2Var2 = null;
                }
                if (gh2Var2 != null) {
                    j2 = gh2Var2.j();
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

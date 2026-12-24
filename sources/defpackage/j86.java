package defpackage;

import sun.misc.Unsafe;
public class j86 extends v86 {
    public final boolean d;

    public j86() {
        super(true);
        ol2 ol2Var;
        ol2 ol2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = ez.a;
        long j = v86.a;
        nl2 nl2Var = (nl2) unsafe.getObjectVolatile(this, j);
        if (nl2Var instanceof ol2) {
            ol2Var = (ol2) nl2Var;
        } else {
            ol2Var = null;
        }
        if (ol2Var != null) {
            v86 j2 = ol2Var.j();
            while (!j2.s()) {
                nl2 nl2Var2 = (nl2) ez.a.getObjectVolatile(j2, j);
                if (nl2Var2 instanceof ol2) {
                    ol2Var2 = (ol2) nl2Var2;
                } else {
                    ol2Var2 = null;
                }
                if (ol2Var2 != null) {
                    j2 = ol2Var2.j();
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

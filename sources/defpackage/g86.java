package defpackage;

import sun.misc.Unsafe;
public class g86 extends s86 {
    public final boolean d;

    public g86() {
        super(true);
        ml2 ml2Var;
        ml2 ml2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = ez.a;
        long j = s86.a;
        ll2 ll2Var = (ll2) unsafe.getObjectVolatile(this, j);
        if (ll2Var instanceof ml2) {
            ml2Var = (ml2) ll2Var;
        } else {
            ml2Var = null;
        }
        if (ml2Var != null) {
            s86 j2 = ml2Var.j();
            while (!j2.s()) {
                ll2 ll2Var2 = (ll2) ez.a.getObjectVolatile(j2, j);
                if (ll2Var2 instanceof ml2) {
                    ml2Var2 = (ml2) ll2Var2;
                } else {
                    ml2Var2 = null;
                }
                if (ml2Var2 != null) {
                    j2 = ml2Var2.j();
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

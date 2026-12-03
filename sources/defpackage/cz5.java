package defpackage;

import sun.misc.Unsafe;
public class cz5 extends oz5 {
    public final boolean d;

    public cz5() {
        super(true);
        ni2 ni2Var;
        ni2 ni2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = qx.a;
        long j = oz5.a;
        mi2 mi2Var = (mi2) unsafe.getObjectVolatile(this, j);
        if (mi2Var instanceof ni2) {
            ni2Var = (ni2) mi2Var;
        } else {
            ni2Var = null;
        }
        if (ni2Var != null) {
            oz5 j2 = ni2Var.j();
            while (!j2.s()) {
                mi2 mi2Var2 = (mi2) qx.a.getObjectVolatile(j2, j);
                if (mi2Var2 instanceof ni2) {
                    ni2Var2 = (ni2) mi2Var2;
                } else {
                    ni2Var2 = null;
                }
                if (ni2Var2 != null) {
                    j2 = ni2Var2.j();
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

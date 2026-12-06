package defpackage;

import sun.misc.Unsafe;
public class tz5 extends f06 {
    public final boolean d;

    public tz5() {
        super(true);
        si2 si2Var;
        si2 si2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = wx.a;
        long j = f06.a;
        ri2 ri2Var = (ri2) unsafe.getObjectVolatile(this, j);
        if (ri2Var instanceof si2) {
            si2Var = (si2) ri2Var;
        } else {
            si2Var = null;
        }
        if (si2Var != null) {
            f06 j2 = si2Var.j();
            while (!j2.s()) {
                ri2 ri2Var2 = (ri2) wx.a.getObjectVolatile(j2, j);
                if (ri2Var2 instanceof si2) {
                    si2Var2 = (si2) ri2Var2;
                } else {
                    si2Var2 = null;
                }
                if (si2Var2 != null) {
                    j2 = si2Var2.j();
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

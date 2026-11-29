package defpackage;

import sun.misc.Unsafe;
public class cx5 extends ox5 {
    public final boolean d;

    public cx5() {
        super(true);
        fi2 fi2Var;
        fi2 fi2Var2;
        boolean z = true;
        y(null);
        Unsafe unsafe = fy.a;
        long j = ox5.a;
        ei2 ei2Var = (ei2) unsafe.getObjectVolatile(this, j);
        if (ei2Var instanceof fi2) {
            fi2Var = (fi2) ei2Var;
        } else {
            fi2Var = null;
        }
        if (fi2Var != null) {
            ox5 j2 = fi2Var.j();
            while (!j2.s()) {
                ei2 ei2Var2 = (ei2) fy.a.getObjectVolatile(j2, j);
                if (ei2Var2 instanceof fi2) {
                    fi2Var2 = (fi2) ei2Var2;
                } else {
                    fi2Var2 = null;
                }
                if (fi2Var2 != null) {
                    j2 = fi2Var2.j();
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

package defpackage;

import java.util.function.IntSupplier;
public final class ru2 extends lu2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final su2 v(yu2 yu2Var) {
        boolean z;
        jz9 jz9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            jz9Var = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            jz9Var = new jz9(this.d);
        }
        su2 su2Var = new su2(s(), jz9Var, this.f, this.g, this.h, this.a);
        q(yu2Var, su2Var);
        return su2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i <= i2) {
            this.f = i;
            this.g = i2;
            return;
        }
        ei6.j(o40.i(i, i2, "range ", ".."));
    }
}

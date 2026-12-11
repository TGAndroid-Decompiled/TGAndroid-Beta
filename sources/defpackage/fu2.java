package defpackage;

import java.util.function.IntSupplier;
public final class fu2 extends zt2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final gu2 v(nu2 nu2Var) {
        boolean z;
        ey9 ey9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            ey9Var = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            ey9Var = new ey9(this.d);
        }
        gu2 gu2Var = new gu2(s(), ey9Var, this.f, this.g, this.h, this.a);
        q(nu2Var, gu2Var);
        return gu2Var;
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
        ih6.i(j10.h(i, i2, "range ", ".."));
    }
}

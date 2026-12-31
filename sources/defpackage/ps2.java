package defpackage;

import java.util.function.IntSupplier;
public final class ps2 extends is2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final qs2 v(oh2 oh2Var) {
        boolean z;
        tu9 tu9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            tu9Var = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            tu9Var = new tu9(this.d);
        }
        qs2 qs2Var = new qs2(s(), tu9Var, this.f, this.g, this.h, this.a);
        q(oh2Var, qs2Var);
        return qs2Var;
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
        qf6.j(c50.h(i, i2, "range ", ".."));
    }
}

package defpackage;

import java.util.function.IntSupplier;
public final class ls2 extends es2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final ms2 v(ss2 ss2Var) {
        boolean z;
        ys9 ys9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            ys9Var = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            ys9Var = new ys9(this.d);
        }
        ms2 ms2Var = new ms2(s(), ys9Var, this.f, this.g, this.h, this.a);
        q(ss2Var, ms2Var);
        return ms2Var;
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
        kr5.i(b00.h(i, i2, "range ", ".."));
    }
}

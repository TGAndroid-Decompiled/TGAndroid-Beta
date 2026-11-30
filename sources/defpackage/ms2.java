package defpackage;

import java.util.function.IntSupplier;
public final class ms2 extends fs2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final ns2 v(ts2 ts2Var) {
        boolean z;
        fu9 fu9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            fu9Var = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            fu9Var = new fu9(this.d);
        }
        ns2 ns2Var = new ns2(s(), fu9Var, this.f, this.g, this.h, this.a);
        q(ts2Var, ns2Var);
        return ns2Var;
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
        wd6.i(b00.h(i, i2, "range ", ".."));
    }
}

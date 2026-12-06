package defpackage;

import java.util.function.IntSupplier;
public final class bu2 extends vt2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final cu2 v(ju2 ju2Var) {
        boolean z;
        rx9 rx9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            rx9Var = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            rx9Var = new rx9(this.d);
        }
        cu2 cu2Var = new cu2(s(), rx9Var, this.f, this.g, this.h, this.a);
        q(ju2Var, cu2Var);
        return cu2Var;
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
        eg6.i(f10.h(i, i2, "range ", ".."));
    }
}

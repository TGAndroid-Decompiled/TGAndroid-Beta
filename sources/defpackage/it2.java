package defpackage;

import java.util.function.IntSupplier;
public final class it2 extends bt2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final jt2 v(pt2 pt2Var) {
        boolean z;
        gt9 gt9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            gt9Var = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            gt9Var = new gt9(this.d);
        }
        jt2 jt2Var = new jt2(s(), gt9Var, this.f, this.g, this.h, this.a);
        q(pt2Var, jt2Var);
        return jt2Var;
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
        no5.i(b10.h(i, i2, "range ", ".."));
    }
}

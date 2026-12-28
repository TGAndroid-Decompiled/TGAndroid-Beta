package defpackage;

import java.util.function.IntSupplier;
public final class eu2 extends xt2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final fu2 v(bl2 bl2Var) {
        boolean z;
        yy9 yy9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            yy9Var = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            yy9Var = new yy9(this.d);
        }
        fu2 fu2Var = new fu2(s(), yy9Var, this.f, this.g, this.h, this.a);
        q(bl2Var, fu2Var);
        return fu2Var;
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
        ji6.l(h50.h(i, i2, "range ", ".."));
    }
}

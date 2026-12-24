package defpackage;

import java.util.function.IntSupplier;
public final class bx2 extends uw2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final cx2 v(ix2 ix2Var) {
        boolean z;
        p8a p8aVar;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            p8aVar = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            p8aVar = new p8a(this.d);
        }
        cx2 cx2Var = new cx2(s(), p8aVar, this.f, this.g, this.h, this.a);
        q(ix2Var, cx2Var);
        return cx2Var;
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
        wo6.j(y50.h(i, i2, "range ", ".."));
    }
}

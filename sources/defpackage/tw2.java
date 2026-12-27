package defpackage;

import java.util.function.IntSupplier;
public final class tw2 extends mw2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final uw2 v(ax2 ax2Var) {
        boolean z;
        i8a i8aVar;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            i8aVar = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            i8aVar = new i8a(this.d);
        }
        uw2 uw2Var = new uw2(s(), i8aVar, this.f, this.g, this.h, this.a);
        q(ax2Var, uw2Var);
        return uw2Var;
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
        po6.j(w50.h(i, i2, "range ", ".."));
    }
}

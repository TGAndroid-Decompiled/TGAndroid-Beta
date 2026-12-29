package defpackage;

import java.util.function.IntSupplier;
public final class fu2 extends yt2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final gu2 v(cl2 cl2Var) {
        boolean z;
        r0a r0aVar;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            r0aVar = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            r0aVar = new r0a(this.d);
        }
        gu2 gu2Var = new gu2(s(), r0aVar, this.f, this.g, this.h, this.a);
        q(cl2Var, gu2Var);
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
        ej6.j(h50.h(i, i2, "range ", ".."));
    }
}

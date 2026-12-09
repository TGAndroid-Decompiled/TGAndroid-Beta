package defpackage;

import java.util.function.IntSupplier;
public final class gu2 extends au2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final hu2 v(ou2 ou2Var) {
        boolean z;
        ny9 ny9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            ny9Var = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            ny9Var = new ny9(this.d);
        }
        hu2 hu2Var = new hu2(s(), ny9Var, this.f, this.g, this.h, this.a);
        q(ou2Var, hu2Var);
        return hu2Var;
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
        jh6.j(k10.h(i, i2, "range ", ".."));
    }
}

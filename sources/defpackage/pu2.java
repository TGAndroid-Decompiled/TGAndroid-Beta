package defpackage;

import java.util.function.IntSupplier;
public final class pu2 extends ju2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final qu2 v(wu2 wu2Var) {
        boolean z;
        i1a i1aVar;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            i1aVar = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            i1aVar = new i1a(this.d);
        }
        qu2 qu2Var = new qu2(s(), i1aVar, this.f, this.g, this.h, this.a);
        q(wu2Var, qu2Var);
        return qu2Var;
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
        vi6.i(o40.i(i, i2, "range ", ".."));
    }
}

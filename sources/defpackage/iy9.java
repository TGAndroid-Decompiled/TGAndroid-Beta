package defpackage;

import android.view.Surface;
public final class iy9 implements oz9 {
    public final jy9 a;
    public final oz9 b;

    public iy9(jy9 jy9Var, oz9 oz9Var) {
        this.a = jy9Var;
        this.b = oz9Var;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            bm.f3(new ku9(this, (byte) 6));
        }
        this.b.a(i, i2);
    }

    @Override
    public final boolean b() {
        return this.b.b();
    }

    @Override
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}

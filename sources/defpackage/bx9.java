package defpackage;

import android.view.Surface;
public final class bx9 implements iy9 {
    public final cx9 a;
    public final iy9 b;

    public bx9(cx9 cx9Var, iy9 iy9Var) {
        this.a = cx9Var;
        this.b = iy9Var;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            pl.e3(new ax9(this, (byte) 0));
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

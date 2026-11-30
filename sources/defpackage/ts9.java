package defpackage;

import android.view.Surface;
public final class ts9 implements zt9 {
    public final us9 a;
    public final zt9 b;

    public ts9(us9 us9Var, zt9 zt9Var) {
        this.a = us9Var;
        this.b = zt9Var;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            gl.d3(new d89(this, (byte) 22));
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

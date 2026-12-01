package defpackage;

import android.view.Surface;
public final class cv9 implements kw9 {
    public final dv9 a;
    public final kw9 b;

    public cv9(dv9 dv9Var, kw9 kw9Var) {
        this.a = dv9Var;
        this.b = kw9Var;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            gl.d3(new ba9(this, (byte) 24));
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

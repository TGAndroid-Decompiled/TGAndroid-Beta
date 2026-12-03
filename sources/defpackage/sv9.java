package defpackage;

import android.view.Surface;
public final class sv9 implements zw9 {
    public final tv9 a;
    public final zw9 b;

    public sv9(tv9 tv9Var, zw9 zw9Var) {
        this.a = tv9Var;
        this.b = zw9Var;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            ol.d3(new ta9(this, (byte) 25));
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

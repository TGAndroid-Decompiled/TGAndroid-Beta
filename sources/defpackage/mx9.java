package defpackage;

import android.view.Surface;
public final class mx9 implements ty9 {
    public final nx9 a;
    public final ty9 b;

    public mx9(nx9 nx9Var, ty9 ty9Var) {
        this.a = nx9Var;
        this.b = ty9Var;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            ul.e3(new lx9(this, (byte) 0));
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

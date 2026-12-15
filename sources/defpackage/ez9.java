package defpackage;

import android.view.Surface;
public final class ez9 implements k0a {
    public final fz9 a;
    public final k0a b;

    public ez9(fz9 fz9Var, k0a k0aVar) {
        this.a = fz9Var;
        this.b = k0aVar;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            bm.f3(new fv9(this, (byte) 7));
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

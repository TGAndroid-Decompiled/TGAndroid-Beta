package defpackage;

import android.view.Surface;
public final class kz9 implements q0a {
    public final lz9 a;
    public final q0a b;

    public kz9(lz9 lz9Var, q0a q0aVar) {
        this.a = lz9Var;
        this.b = q0aVar;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            bm.f3(new du9(this, (byte) 8));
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

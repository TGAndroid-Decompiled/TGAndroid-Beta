package defpackage;

import android.view.Surface;
public final class hz9 implements n0a {
    public final iz9 a;
    public final n0a b;

    public hz9(iz9 iz9Var, n0a n0aVar) {
        this.a = iz9Var;
        this.b = n0aVar;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            bm.f3(new iv9(this, (byte) 7));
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

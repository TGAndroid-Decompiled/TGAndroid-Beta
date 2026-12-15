package defpackage;

import android.view.Surface;
public final class iz9 implements o0a {
    public final jz9 a;
    public final o0a b;

    public iz9(jz9 jz9Var, o0a o0aVar) {
        this.a = jz9Var;
        this.b = o0aVar;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            bm.f3(new jv9(this, (byte) 7));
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

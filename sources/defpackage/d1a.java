package defpackage;

import android.view.Surface;
public final class d1a implements j2a {
    public final e1a a;
    public final j2a b;

    public d1a(e1a e1aVar, j2a j2aVar) {
        this.a = e1aVar;
        this.b = j2aVar;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            bm.g3(new gx9(this, (byte) 7));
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

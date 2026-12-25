package defpackage;

import android.view.Surface;
public final class k7a implements r8a {
    public final l7a a;
    public final r8a b;

    public k7a(l7a l7aVar, r8a r8aVar) {
        this.a = l7aVar;
        this.b = r8aVar;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            cn.g3(new ov9(this, (byte) 16));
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

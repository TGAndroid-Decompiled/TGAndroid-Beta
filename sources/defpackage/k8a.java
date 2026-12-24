package defpackage;

import android.view.Surface;
public final class k8a implements r9a {
    public final l8a a;
    public final r9a b;

    public k8a(l8a l8aVar, r9a r9aVar) {
        this.a = l8aVar;
        this.b = r9aVar;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            cn.g3(new hy9(this, (byte) 14));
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

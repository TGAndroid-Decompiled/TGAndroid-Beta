package defpackage;

import android.view.Surface;
public final class d8a implements k9a {
    public final e8a a;
    public final k9a b;

    public d8a(e8a e8aVar, k9a k9aVar) {
        this.a = e8aVar;
        this.b = k9aVar;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            an.h3(new ay9(this, (byte) 14));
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

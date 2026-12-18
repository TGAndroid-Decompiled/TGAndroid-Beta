package defpackage;

import android.view.Surface;
public final class g7a implements c8a {
    public final r7a a;

    public g7a(r7a r7aVar) {
        this.a = r7aVar;
    }

    @Override
    public final void a(int i, int i2) {
        cm.f3(new iu(this, i / i2, (byte) 5));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final Surface getSurface() {
        return this.a.u0;
    }
}

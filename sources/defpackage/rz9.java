package defpackage;

import android.view.Surface;
public final class rz9 implements n0a {
    public final c0a a;

    public rz9(c0a c0aVar) {
        this.a = c0aVar;
    }

    @Override
    public final void a(int i, int i2) {
        bm.f3(new gu(this, i / i2, (byte) 4));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final Surface getSurface() {
        return this.a.r0;
    }
}

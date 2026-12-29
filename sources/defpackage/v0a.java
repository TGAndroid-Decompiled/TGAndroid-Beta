package defpackage;

import android.view.Surface;
public final class v0a implements o1a {
    public final d1a a;

    public v0a(d1a d1aVar) {
        this.a = d1aVar;
    }

    @Override
    public final void a(int i, int i2) {
        nm.h3(new su(this, i / i2, (byte) 5));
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

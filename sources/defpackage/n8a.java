package defpackage;

import android.view.Surface;
public final class n8a implements k9a {
    public final y8a a;

    public n8a(y8a y8aVar) {
        this.a = y8aVar;
    }

    @Override
    public final void a(int i, int i2) {
        an.h3(new gv(this, i / i2, (byte) 5));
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

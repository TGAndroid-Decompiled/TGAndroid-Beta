package defpackage;

import android.view.Surface;
public final class n1a implements j2a {
    public final y1a a;

    public n1a(y1a y1aVar) {
        this.a = y1aVar;
    }

    @Override
    public final void a(int i, int i2) {
        bm.g3(new gu(this, i / i2, (byte) 4));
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

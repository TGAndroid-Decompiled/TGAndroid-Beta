package defpackage;

import android.view.Surface;
public final class sz9 implements o0a {
    public final d0a a;

    public sz9(d0a d0aVar) {
        this.a = d0aVar;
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

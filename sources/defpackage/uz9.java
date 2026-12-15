package defpackage;

import android.view.Surface;
public final class uz9 implements q0a {
    public final f0a a;

    public uz9(f0a f0aVar) {
        this.a = f0aVar;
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

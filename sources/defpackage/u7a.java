package defpackage;

import android.view.Surface;
public final class u7a implements r8a {
    public final f8a a;

    public u7a(f8a f8aVar) {
        this.a = f8aVar;
    }

    @Override
    public final void a(int i, int i2) {
        cn.g3(new iv(this, i / i2, (byte) 5));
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

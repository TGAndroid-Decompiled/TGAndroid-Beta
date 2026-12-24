package defpackage;

import android.view.Surface;
public final class u8a implements r9a {
    public final f9a a;

    public u8a(f9a f9aVar) {
        this.a = f9aVar;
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

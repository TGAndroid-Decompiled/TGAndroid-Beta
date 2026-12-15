package defpackage;

import android.view.Surface;
public final class oz9 implements k0a {
    public final zz9 a;

    public oz9(zz9 zz9Var) {
        this.a = zz9Var;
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

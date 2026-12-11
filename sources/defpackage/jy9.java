package defpackage;

import android.view.Surface;
public final class jy9 implements fz9 {
    public final uy9 a;

    public jy9(uy9 uy9Var) {
        this.a = uy9Var;
    }

    @Override
    public final void a(int i, int i2) {
        am.f3(new fu(this, i / i2, (byte) 4));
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

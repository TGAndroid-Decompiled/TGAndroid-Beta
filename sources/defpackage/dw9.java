package defpackage;

import android.view.Surface;
public final class dw9 implements ax9 {
    public final ow9 a;

    public dw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override
    public final void a(int i, int i2) {
        ol.d3(new ut(this, i / i2, (byte) 4));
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

package defpackage;

import android.view.Surface;
public final class cw9 implements zw9 {
    public final nw9 a;

    public cw9(nw9 nw9Var) {
        this.a = nw9Var;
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

package defpackage;

import android.view.Surface;
public final class nv9 implements lw9 {
    public final yv9 a;

    public nv9(yv9 yv9Var) {
        this.a = yv9Var;
    }

    @Override
    public final void a(int i, int i2) {
        gl.d3(new gt(this, i / i2, (byte) 4));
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

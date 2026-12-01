package defpackage;

import android.view.Surface;
public final class mv9 implements kw9 {
    public final xv9 a;

    public mv9(xv9 xv9Var) {
        this.a = xv9Var;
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

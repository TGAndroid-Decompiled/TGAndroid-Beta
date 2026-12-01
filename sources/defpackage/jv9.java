package defpackage;

import android.view.Surface;
public final class jv9 implements hw9 {
    public final uv9 a;

    public jv9(uv9 uv9Var) {
        this.a = uv9Var;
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

package defpackage;

import android.view.Surface;
public final class dt9 implements zt9 {
    public final ot9 a;

    public dt9(ot9 ot9Var) {
        this.a = ot9Var;
    }

    @Override
    public final void a(int i, int i2) {
        gl.d3(new ht(this, i / i2, (byte) 4));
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

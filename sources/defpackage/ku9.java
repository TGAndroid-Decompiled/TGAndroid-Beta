package defpackage;

import android.view.Surface;
public final class ku9 implements iv9 {
    public final vu9 a;

    public ku9(vu9 vu9Var) {
        this.a = vu9Var;
    }

    @Override
    public final void a(int i, int i2) {
        hl.d3(new ht(this, i / i2, (byte) 4));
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

package defpackage;

import android.view.Surface;
public final class lt9 implements ju9 {
    public final wt9 a;

    public lt9(wt9 wt9Var) {
        this.a = wt9Var;
    }

    @Override
    public final void a(int i, int i2) {
        hm.c3(new iu(this, i / i2, (byte) 4));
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

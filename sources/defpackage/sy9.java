package defpackage;

import android.view.Surface;
public final class sy9 implements oz9 {
    public final dz9 a;

    public sy9(dz9 dz9Var) {
        this.a = dz9Var;
    }

    @Override
    public final void a(int i, int i2) {
        bm.f3(new fu(this, i / i2, (byte) 4));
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

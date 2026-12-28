package defpackage;

import android.view.Surface;
public final class cz9 implements vz9 {
    public final kz9 a;

    public cz9(kz9 kz9Var) {
        this.a = kz9Var;
    }

    @Override
    public final void a(int i, int i2) {
        nm.h3(new su(this, i / i2, (byte) 5));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final Surface getSurface() {
        return this.a.u0;
    }
}

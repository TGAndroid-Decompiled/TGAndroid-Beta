package defpackage;

import android.view.Surface;
public final class bt9 implements ju9 {
    public final ct9 a;
    public final ju9 b;

    public bt9(ct9 ct9Var, ju9 ju9Var) {
        this.a = ct9Var;
        this.b = ju9Var;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            hm.c3(new j89(this, (byte) 23));
        }
        this.b.a(i, i2);
    }

    @Override
    public final boolean b() {
        return this.b.b();
    }

    @Override
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}

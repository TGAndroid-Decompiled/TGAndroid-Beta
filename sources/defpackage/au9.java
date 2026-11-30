package defpackage;

import android.view.Surface;
public final class au9 implements iv9 {
    public final bu9 a;
    public final iv9 b;

    public au9(bu9 bu9Var, iv9 iv9Var) {
        this.a = bu9Var;
        this.b = iv9Var;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            hl.d3(new j99(this, (byte) 22));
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

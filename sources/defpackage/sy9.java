package defpackage;

import android.view.Surface;
public final class sy9 implements vz9 {
    public final ty9 a;
    public final vz9 b;

    public sy9(ty9 ty9Var, vz9 vz9Var) {
        this.a = ty9Var;
        this.b = vz9Var;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            nm.h3(new vm9(this, (byte) 17));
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

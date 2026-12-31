package defpackage;

import android.view.Surface;
public final class nu9 implements pv9 {
    public final ou9 a;
    public final pv9 b;

    public nu9(ou9 ou9Var, pv9 pv9Var) {
        this.a = ou9Var;
        this.b = pv9Var;
    }

    @Override
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            pm.h3(new jj9(this, (byte) 16));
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

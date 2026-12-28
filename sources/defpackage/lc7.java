package defpackage;

import android.content.Context;
public final class lc7 extends e02 {
    public final e02 C0;
    public final boolean D0;
    public final vc7 E0;

    public lc7(vc7 vc7Var, Context context, int i, wie wieVar, e02 e02Var, boolean z) {
        super(i, wieVar, context, false);
        this.E0 = vc7Var;
        this.C0 = e02Var;
        this.D0 = z;
    }

    @Override
    public final boolean b() {
        return this.C0.b();
    }

    @Override
    public final boolean c() {
        return this.C0.c();
    }

    @Override
    public final boolean f() {
        if (this.D0 && this.E0.x0 && this.w <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int getFillColor() {
        return this.C0.getFillColor();
    }

    @Override
    public final boolean j() {
        return this.C0.j();
    }
}

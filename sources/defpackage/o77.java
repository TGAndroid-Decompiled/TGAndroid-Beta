package defpackage;

import android.content.Context;
public final class o77 extends ez1 {
    public final boolean A0;
    public final x77 B0;
    public final ez1 z0;

    public o77(x77 x77Var, Context context, int i, kqb kqbVar, ez1 ez1Var, boolean z) {
        super(i, kqbVar, context, false);
        this.B0 = x77Var;
        this.z0 = ez1Var;
        this.A0 = z;
    }

    @Override
    public final boolean b() {
        return this.z0.b();
    }

    @Override
    public final boolean c() {
        return this.z0.c();
    }

    @Override
    public final boolean d() {
        if (this.A0 && this.B0.u0 && this.w <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override
    public final boolean j() {
        return this.z0.j();
    }
}

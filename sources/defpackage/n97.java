package defpackage;

import android.content.Context;
public final class n97 extends bz1 {
    public final bz1 C0;
    public final boolean D0;
    public final w97 E0;

    public n97(w97 w97Var, Context context, int i, wue wueVar, bz1 bz1Var, boolean z) {
        super(i, wueVar, context, false);
        this.E0 = w97Var;
        this.C0 = bz1Var;
        this.D0 = z;
    }

    @Override
    public final boolean b() {
        return this.C0.b();
    }

    @Override
    public final boolean e() {
        return this.C0.e();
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

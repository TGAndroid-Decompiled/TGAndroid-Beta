package defpackage;

import android.content.Context;
public final class bb7 extends h02 {
    public final boolean A0;
    public final kb7 B0;
    public final h02 z0;

    public bb7(kb7 kb7Var, Context context, int i, nvb nvbVar, h02 h02Var, boolean z) {
        super(i, nvbVar, context, false);
        this.B0 = kb7Var;
        this.z0 = h02Var;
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
    public final boolean f() {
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

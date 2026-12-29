package defpackage;

import android.content.Context;
public final class rd7 extends f02 {
    public final f02 C0;
    public final boolean D0;
    public final be7 E0;

    public rd7(be7 be7Var, Context context, int i, ule uleVar, f02 f02Var, boolean z) {
        super(i, uleVar, context, false);
        this.E0 = be7Var;
        this.C0 = f02Var;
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

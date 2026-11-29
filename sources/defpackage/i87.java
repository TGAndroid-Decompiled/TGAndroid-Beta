package defpackage;

import android.content.Context;
public final class i87 extends a02 {
    public final boolean A0;
    public final r87 B0;
    public final a02 z0;

    public i87(r87 r87Var, Context context, int i, wqb wqbVar, a02 a02Var, boolean z) {
        super(i, wqbVar, context, false);
        this.B0 = r87Var;
        this.z0 = a02Var;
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

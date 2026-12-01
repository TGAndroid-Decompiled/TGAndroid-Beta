package defpackage;

import android.content.Context;
public final class r97 extends pz1 {
    public final boolean A0;
    public final aa7 B0;
    public final pz1 z0;

    public r97(aa7 aa7Var, Context context, int i, ysb ysbVar, pz1 pz1Var, boolean z) {
        super(i, ysbVar, context, false);
        this.B0 = aa7Var;
        this.z0 = pz1Var;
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

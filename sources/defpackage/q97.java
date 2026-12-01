package defpackage;

import android.content.Context;
public final class q97 extends pz1 {
    public final boolean A0;
    public final z97 B0;
    public final pz1 z0;

    public q97(z97 z97Var, Context context, int i, atb atbVar, pz1 pz1Var, boolean z) {
        super(i, atbVar, context, false);
        this.B0 = z97Var;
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

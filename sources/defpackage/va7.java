package defpackage;

import android.content.Context;
public final class va7 extends c02 {
    public final boolean A0;
    public final eb7 B0;
    public final c02 z0;

    public va7(eb7 eb7Var, Context context, int i, hvb hvbVar, c02 c02Var, boolean z) {
        super(i, hvbVar, context, false);
        this.B0 = eb7Var;
        this.z0 = c02Var;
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

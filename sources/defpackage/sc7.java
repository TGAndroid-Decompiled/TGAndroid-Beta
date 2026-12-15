package defpackage;

import android.content.Context;
public final class sc7 extends i02 {
    public final boolean A0;
    public final bd7 B0;
    public final i02 z0;

    public sc7(bd7 bd7Var, Context context, int i, yxb yxbVar, i02 i02Var, boolean z) {
        super(i, yxbVar, context, false);
        this.B0 = bd7Var;
        this.z0 = i02Var;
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

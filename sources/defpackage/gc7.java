package defpackage;

import android.content.Context;
public final class gc7 extends l02 {
    public final boolean A0;
    public final pc7 B0;
    public final l02 z0;

    public gc7(pc7 pc7Var, Context context, int i, iwb iwbVar, l02 l02Var, boolean z) {
        super(i, iwbVar, context, false);
        this.B0 = pc7Var;
        this.z0 = l02Var;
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

package defpackage;

import android.content.Context;
public final class la7 extends d02 {
    public final boolean A0;
    public final ua7 B0;
    public final d02 z0;

    public la7(ua7 ua7Var, Context context, int i, stb stbVar, d02 d02Var, boolean z) {
        super(i, stbVar, context, false);
        this.B0 = ua7Var;
        this.z0 = d02Var;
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

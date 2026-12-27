package defpackage;

import android.content.Context;
public final class mj7 extends z12 {
    public final z12 C0;
    public final boolean D0;
    public final vj7 E0;

    public mj7(vj7 vj7Var, Context context, int i, krd krdVar, z12 z12Var, boolean z) {
        super(i, krdVar, context, false);
        this.E0 = vj7Var;
        this.C0 = z12Var;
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

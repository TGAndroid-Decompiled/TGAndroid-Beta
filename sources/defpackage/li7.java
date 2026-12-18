package defpackage;

import android.content.Context;
public final class li7 extends j12 {
    public final j12 C0;
    public final boolean D0;
    public final ui7 E0;

    public li7(ui7 ui7Var, Context context, int i, f6c f6cVar, j12 j12Var, boolean z) {
        super(i, f6cVar, context, false);
        this.E0 = ui7Var;
        this.C0 = j12Var;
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
    public final boolean e() {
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

package defpackage;

import android.content.Context;
public final class dz3 extends de0 {
    public final gz3 H;

    public dz3(gz3 gz3Var, Context context) {
        super(context);
        this.H = gz3Var;
    }

    @Override
    public final void invalidate() {
        if (uk5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (uk5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

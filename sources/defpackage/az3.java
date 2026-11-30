package defpackage;

import android.content.Context;
public final class az3 extends de0 {
    public final dz3 H;

    public az3(dz3 dz3Var, Context context) {
        super(context);
        this.H = dz3Var;
    }

    @Override
    public final void invalidate() {
        if (qj5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (qj5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

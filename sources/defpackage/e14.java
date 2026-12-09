package defpackage;

import android.content.Context;
public final class e14 extends lf0 {
    public final h14 H;

    public e14(h14 h14Var, Context context) {
        super(context);
        this.H = h14Var;
    }

    @Override
    public final void invalidate() {
        if (eo5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (eo5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

package defpackage;

import android.content.Context;
public final class c14 extends lf0 {
    public final f14 H;

    public c14(f14 f14Var, Context context) {
        super(context);
        this.H = f14Var;
    }

    @Override
    public final void invalidate() {
        if (do5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (do5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

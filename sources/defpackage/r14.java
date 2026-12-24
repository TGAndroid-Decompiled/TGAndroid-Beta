package defpackage;

import android.content.Context;
public final class r14 extends mf0 {
    public final u14 H;

    public r14(u14 u14Var, Context context) {
        super(context);
        this.H = u14Var;
    }

    @Override
    public final void invalidate() {
        if (op5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (op5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

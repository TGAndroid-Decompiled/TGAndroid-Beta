package defpackage;

import android.content.Context;
public final class s14 extends mf0 {
    public final v14 H;

    public s14(v14 v14Var, Context context) {
        super(context);
        this.H = v14Var;
    }

    @Override
    public final void invalidate() {
        if (bp5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (bp5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

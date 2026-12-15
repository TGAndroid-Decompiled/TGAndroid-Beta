package defpackage;

import android.content.Context;
public final class p14 extends mf0 {
    public final s14 H;

    public p14(s14 s14Var, Context context) {
        super(context);
        this.H = s14Var;
    }

    @Override
    public final void invalidate() {
        if (yo5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (yo5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

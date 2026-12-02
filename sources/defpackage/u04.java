package defpackage;

import android.content.Context;
public final class u04 extends af0 {
    public final x04 H;

    public u04(x04 x04Var, Context context) {
        super(context);
        this.H = x04Var;
    }

    @Override
    public final void invalidate() {
        if (mm5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (mm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

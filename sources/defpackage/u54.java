package defpackage;

import android.content.Context;
public final class u54 extends yg0 {
    public final x54 K;

    public u54(x54 x54Var, Context context) {
        super(context);
        this.K = x54Var;
    }

    @Override
    public final void invalidate() {
        if (cv5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (cv5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

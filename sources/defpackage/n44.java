package defpackage;

import android.content.Context;
public final class n44 extends xf0 {
    public final q44 K;

    public n44(q44 q44Var, Context context) {
        super(context);
        this.K = q44Var;
    }

    @Override
    public final void invalidate() {
        if (vt5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (vt5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

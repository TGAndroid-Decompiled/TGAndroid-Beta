package defpackage;

import android.content.Context;
public final class o54 extends vg0 {
    public final r54 K;

    public o54(r54 r54Var, Context context) {
        super(context);
        this.K = r54Var;
    }

    @Override
    public final void invalidate() {
        if (tu5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (tu5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

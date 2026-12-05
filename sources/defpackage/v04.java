package defpackage;

import android.content.Context;
public final class v04 extends bf0 {
    public final y04 H;

    public v04(y04 y04Var, Context context) {
        super(context);
        this.H = y04Var;
    }

    @Override
    public final void invalidate() {
        if (um5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (um5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

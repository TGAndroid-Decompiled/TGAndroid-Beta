package defpackage;

import android.content.Context;
public final class a04 extends ne0 {
    public final d04 H;

    public a04(d04 d04Var, Context context) {
        super(context);
        this.H = d04Var;
    }

    @Override
    public final void invalidate() {
        if (sl5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (sl5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

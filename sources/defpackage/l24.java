package defpackage;

import android.content.Context;
public final class l24 extends cg0 {
    public final o24 K;

    public l24(o24 o24Var, Context context) {
        super(context);
        this.K = o24Var;
    }

    @Override
    public final void invalidate() {
        if (gp5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (gp5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

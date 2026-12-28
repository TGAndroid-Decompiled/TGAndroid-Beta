package defpackage;

import android.content.Context;
public final class k24 extends cg0 {
    public final n24 K;

    public k24(n24 n24Var, Context context) {
        super(context);
        this.K = n24Var;
    }

    @Override
    public final void invalidate() {
        if (ep5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ep5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

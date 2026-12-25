package defpackage;

import android.content.Context;
public final class s54 extends yg0 {
    public final v54 K;

    public s54(v54 v54Var, Context context) {
        super(context);
        this.K = v54Var;
    }

    @Override
    public final void invalidate() {
        if (yu5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (yu5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

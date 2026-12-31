package defpackage;

import android.content.Context;
public final class r04 extends wf0 {
    public final u04 K;

    public r04(u04 u04Var, Context context) {
        super(context);
        this.K = u04Var;
    }

    @Override
    public final void invalidate() {
        if (cm5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (cm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}

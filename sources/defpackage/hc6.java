package defpackage;

import android.view.View;
public final class hc6 extends fd3 {
    public final k98 F;

    public hc6(k98 k98Var) {
        this.F = k98Var;
    }

    @Override
    public final float A(View view) {
        return 0.5f;
    }

    @Override
    public final void M() {
        this.F.c.invalidate();
    }

    @Override
    public final void P(yc9 yc9Var) {
        this.F.c.invalidate();
    }
}

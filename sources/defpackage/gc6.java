package defpackage;

import android.view.View;
public final class gc6 extends fd3 {
    public final h98 F;

    public gc6(h98 h98Var) {
        this.F = h98Var;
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
    public final void P(vc9 vc9Var) {
        this.F.c.invalidate();
    }
}

package defpackage;

import android.view.View;
public final class hm6 extends rh3 {
    public final yk8 F;

    public hm6(yk8 yk8Var) {
        this.F = yk8Var;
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
    public final void P(vo9 vo9Var) {
        this.F.c.invalidate();
    }
}

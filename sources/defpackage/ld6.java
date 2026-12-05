package defpackage;

import android.view.View;
public final class ld6 extends yd3 {
    public final kb8 F;

    public ld6(kb8 kb8Var) {
        this.F = kb8Var;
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
    public final void P(ue9 ue9Var) {
        this.F.c.invalidate();
    }
}

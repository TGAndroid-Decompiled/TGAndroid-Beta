package defpackage;

import android.view.View;
public final class qd6 extends ee3 {
    public final rb8 F;

    public qd6(rb8 rb8Var) {
        this.F = rb8Var;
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
    public final void P(ef9 ef9Var) {
        this.F.c.invalidate();
    }
}

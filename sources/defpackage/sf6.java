package defpackage;

import android.view.View;
public final class sf6 extends ve3 {
    public final pd8 F;

    public sf6(pd8 pd8Var) {
        this.F = pd8Var;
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
    public final void P(bh9 bh9Var) {
        this.F.c.invalidate();
    }
}

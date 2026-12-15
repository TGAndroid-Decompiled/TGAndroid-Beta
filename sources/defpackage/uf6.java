package defpackage;

import android.view.View;
public final class uf6 extends ve3 {
    public final sd8 F;

    public uf6(sd8 sd8Var) {
        this.F = sd8Var;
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
    public final void P(eh9 eh9Var) {
        this.F.c.invalidate();
    }
}

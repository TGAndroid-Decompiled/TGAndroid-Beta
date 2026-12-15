package defpackage;

import android.view.View;
public final class vf6 extends ve3 {
    public final td8 F;

    public vf6(td8 td8Var) {
        this.F = td8Var;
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
    public final void P(fh9 fh9Var) {
        this.F.c.invalidate();
    }
}

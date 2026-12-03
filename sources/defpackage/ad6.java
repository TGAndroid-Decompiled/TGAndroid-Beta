package defpackage;

import android.view.View;
public final class ad6 extends yd3 {
    public final aa8 F;

    public ad6(aa8 aa8Var) {
        this.F = aa8Var;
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
    public final void P(od9 od9Var) {
        this.F.c.invalidate();
    }
}

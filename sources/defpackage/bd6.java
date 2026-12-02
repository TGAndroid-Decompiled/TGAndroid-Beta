package defpackage;

import android.view.View;
public final class bd6 extends yd3 {
    public final ba8 F;

    public bd6(ba8 ba8Var) {
        this.F = ba8Var;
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
    public final void P(pd9 pd9Var) {
        this.F.c.invalidate();
    }
}

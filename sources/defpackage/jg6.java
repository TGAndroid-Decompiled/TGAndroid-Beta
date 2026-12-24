package defpackage;

import android.view.View;
public final class jg6 extends qe3 {
    public final kf8 F;

    public jg6(kf8 kf8Var) {
        this.F = kf8Var;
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
    public final void P(cj9 cj9Var) {
        this.F.c.invalidate();
    }
}

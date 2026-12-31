package defpackage;

import android.view.View;
public final class nc6 extends ad3 {
    public final ra8 F;

    public nc6(ra8 ra8Var) {
        this.F = ra8Var;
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
    public final void P(rc9 rc9Var) {
        this.F.c.invalidate();
    }
}

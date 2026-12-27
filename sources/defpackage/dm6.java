package defpackage;

import android.view.View;
public final class dm6 extends lh3 {
    public final tl8 F;

    public dm6(tl8 tl8Var) {
        this.F = tl8Var;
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
    public final void P(pp9 pp9Var) {
        this.F.c.invalidate();
    }
}

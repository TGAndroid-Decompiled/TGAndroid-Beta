package defpackage;

import android.view.View;
public final class jb6 extends lc3 {
    public final h88 F;

    public jb6(h88 h88Var) {
        this.F = h88Var;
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
    public final void P(ub9 ub9Var) {
        this.F.c.invalidate();
    }
}

package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class b6 extends f6 {
    public final byte d = 1;
    public final FrameLayout e;

    public b6(rl3 rl3Var, Context context, tm4 tm4Var) {
        super(context, null, tm4Var);
        this.e = rl3Var;
    }

    @Override
    public final void g(wk9 wk9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.g(wk9Var);
                float totalVisibility = getTotalVisibility();
                a6 a6Var = ((y30) frameLayout).J0;
                if (a6Var != null) {
                    a6Var.setTranslationY(totalVisibility * nm.M(-11.0f));
                    return;
                }
                return;
            default:
                super.g(wk9Var);
                ((rl3) frameLayout).invalidate();
                return;
        }
    }

    public b6(y30 y30Var, Context context, ule uleVar, tm4 tm4Var) {
        super(context, uleVar, tm4Var);
        this.e = y30Var;
    }
}

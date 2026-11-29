package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends f6 {
    public final byte d = 1;
    public final FrameLayout e;

    public c6(pj3 pj3Var, Context context, bj4 bj4Var) {
        super(context, null, bj4Var);
        this.e = pj3Var;
    }

    @Override
    public final void f(pd9 pd9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.f(pd9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((x20) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * hm.L(-11.0f));
                    return;
                }
                return;
            default:
                super.f(pd9Var);
                ((pj3) frameLayout).invalidate();
                return;
        }
    }

    public c6(x20 x20Var, Context context, wqb wqbVar, bj4 bj4Var) {
        super(context, wqbVar, bj4Var);
        this.e = x20Var;
    }
}

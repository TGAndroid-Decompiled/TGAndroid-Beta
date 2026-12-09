package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends g6 {
    public final byte d = 0;
    public final FrameLayout e;

    public c6(qk3 qk3Var, Context context, hl4 hl4Var) {
        super(context, null, hl4Var);
        this.e = qk3Var;
    }

    @Override
    public final void h(aj9 aj9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.h(aj9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((f30) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * bm.M(-11.0f));
                    return;
                }
                return;
            default:
                super.h(aj9Var);
                ((qk3) frameLayout).invalidate();
                return;
        }
    }

    public c6(f30 f30Var, Context context, iwb iwbVar, hl4 hl4Var) {
        super(context, iwbVar, hl4Var);
        this.e = f30Var;
    }
}

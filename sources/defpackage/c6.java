package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends g6 {
    public final byte d = 0;
    public final FrameLayout e;

    public c6(pk3 pk3Var, Context context, hl4 hl4Var) {
        super(context, null, hl4Var);
        this.e = pk3Var;
    }

    @Override
    public final void h(ri9 ri9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.h(ri9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((e30) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * am.M(-11.0f));
                    return;
                }
                return;
            default:
                super.h(ri9Var);
                ((pk3) frameLayout).invalidate();
                return;
        }
    }

    public c6(e30 e30Var, Context context, ewb ewbVar, hl4 hl4Var) {
        super(context, ewbVar, hl4Var);
        this.e = e30Var;
    }
}

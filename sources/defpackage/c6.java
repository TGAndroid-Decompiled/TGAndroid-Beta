package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends f6 {
    public final byte d = 1;
    public final FrameLayout e;

    public c6(gk3 gk3Var, Context context, pk4 pk4Var) {
        super(context, null, pk4Var);
        this.e = gk3Var;
    }

    @Override
    public final void e(gg9 gg9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(gg9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((u20) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * ol.M(-11.0f));
                    return;
                }
                return;
            default:
                super.e(gg9Var);
                ((gk3) frameLayout).invalidate();
                return;
        }
    }

    public c6(u20 u20Var, Context context, rtb rtbVar, pk4 pk4Var) {
        super(context, rtbVar, pk4Var);
        this.e = u20Var;
    }
}

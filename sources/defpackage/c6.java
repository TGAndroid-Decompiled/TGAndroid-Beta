package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends f6 {
    public final byte d = 1;
    public final FrameLayout e;

    public c6(gk3 gk3Var, Context context, bl4 bl4Var) {
        super(context, null, bl4Var);
        this.e = gk3Var;
    }

    @Override
    public final void e(mh9 mh9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(mh9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((v20) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * pl.M(-11.0f));
                    return;
                }
                return;
            default:
                super.e(mh9Var);
                ((gk3) frameLayout).invalidate();
                return;
        }
    }

    public c6(v20 v20Var, Context context, hvb hvbVar, bl4 bl4Var) {
        super(context, hvbVar, bl4Var);
        this.e = v20Var;
    }
}

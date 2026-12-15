package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends g6 {
    public final byte d = 1;
    public final FrameLayout e;

    public c6(cl3 cl3Var, Context context, tl4 tl4Var) {
        super(context, null, tl4Var);
        this.e = cl3Var;
    }

    @Override
    public final void d(tj9 tj9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.d(tj9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((e30) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * bm.M(-11.0f));
                    return;
                }
                return;
            default:
                super.d(tj9Var);
                ((cl3) frameLayout).invalidate();
                return;
        }
    }

    public c6(e30 e30Var, Context context, rxb rxbVar, tl4 tl4Var) {
        super(context, rxbVar, tl4Var);
        this.e = e30Var;
    }
}

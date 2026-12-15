package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends g6 {
    public final byte d = 1;
    public final FrameLayout e;

    public c6(dl3 dl3Var, Context context, wl4 wl4Var) {
        super(context, null, wl4Var);
        this.e = dl3Var;
    }

    @Override
    public final void d(zj9 zj9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.d(zj9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((e30) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * bm.M(-11.0f));
                    return;
                }
                return;
            default:
                super.d(zj9Var);
                ((dl3) frameLayout).invalidate();
                return;
        }
    }

    public c6(e30 e30Var, Context context, cyb cybVar, wl4 wl4Var) {
        super(context, cybVar, wl4Var);
        this.e = e30Var;
    }
}

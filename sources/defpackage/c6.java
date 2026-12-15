package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends g6 {
    public final byte d = 1;
    public final FrameLayout e;

    public c6(dl3 dl3Var, Context context, vl4 vl4Var) {
        super(context, null, vl4Var);
        this.e = dl3Var;
    }

    @Override
    public final void d(wj9 wj9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.d(wj9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((e30) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * bm.M(-11.0f));
                    return;
                }
                return;
            default:
                super.d(wj9Var);
                ((dl3) frameLayout).invalidate();
                return;
        }
    }

    public c6(e30 e30Var, Context context, yxb yxbVar, vl4 vl4Var) {
        super(context, yxbVar, vl4Var);
        this.e = e30Var;
    }
}

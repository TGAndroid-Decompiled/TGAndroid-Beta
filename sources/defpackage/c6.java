package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends f6 {
    public final byte d = 0;
    public final FrameLayout e;

    public c6(nj3 nj3Var, Context context, wj4 wj4Var) {
        super(context, null, wj4Var);
        this.e = nj3Var;
    }

    @Override
    public final void e(qf9 qf9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(qf9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((h20) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * gl.M(-11.0f));
                    return;
                }
                return;
            default:
                super.e(qf9Var);
                ((nj3) frameLayout).invalidate();
                return;
        }
    }

    public c6(h20 h20Var, Context context, ysb ysbVar, wj4 wj4Var) {
        super(context, ysbVar, wj4Var);
        this.e = h20Var;
    }
}

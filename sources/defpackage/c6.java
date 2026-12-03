package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends f6 {
    public final byte d = 1;
    public final FrameLayout e;

    public c6(hk3 hk3Var, Context context, qk4 qk4Var) {
        super(context, null, qk4Var);
        this.e = hk3Var;
    }

    @Override
    public final void e(hg9 hg9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(hg9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((v20) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * pl.M(-11.0f));
                    return;
                }
                return;
            default:
                super.e(hg9Var);
                ((hk3) frameLayout).invalidate();
                return;
        }
    }

    public c6(v20 v20Var, Context context, stb stbVar, qk4 qk4Var) {
        super(context, stbVar, qk4Var);
        this.e = v20Var;
    }
}

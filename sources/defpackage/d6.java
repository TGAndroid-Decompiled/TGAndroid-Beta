package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class d6 extends h6 {
    public final byte d = 1;
    public final FrameLayout e;

    public d6(bk3 bk3Var, Context context, gk4 gk4Var) {
        super(context, null, gk4Var);
        this.e = bk3Var;
    }

    @Override
    public final void g(lf9 lf9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.g(lf9Var);
                float totalVisibility = getTotalVisibility();
                c6 c6Var = ((t30) frameLayout).J0;
                if (c6Var != null) {
                    c6Var.setTranslationY(totalVisibility * pm.M(-11.0f));
                    return;
                }
                return;
            default:
                super.g(lf9Var);
                ((bk3) frameLayout).invalidate();
                return;
        }
    }

    public d6(t30 t30Var, Context context, wue wueVar, gk4 gk4Var) {
        super(context, wueVar, gk4Var);
        this.e = t30Var;
    }
}

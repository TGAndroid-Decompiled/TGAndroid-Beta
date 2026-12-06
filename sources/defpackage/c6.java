package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends g6 {
    public final byte d = 0;
    public final FrameLayout e;

    public c6(mk3 mk3Var, Context context, dl4 dl4Var) {
        super(context, null, dl4Var);
        this.e = mk3Var;
    }

    @Override
    public final void h(xh9 xh9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.h(xh9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((a30) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * ul.M(-11.0f));
                    return;
                }
                return;
            default:
                super.h(xh9Var);
                ((mk3) frameLayout).invalidate();
                return;
        }
    }

    public c6(a30 a30Var, Context context, nvb nvbVar, dl4 dl4Var) {
        super(context, nvbVar, dl4Var);
        this.e = a30Var;
    }
}

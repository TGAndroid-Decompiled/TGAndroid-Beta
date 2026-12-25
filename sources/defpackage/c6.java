package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends g6 {
    public final byte d = 0;
    public final FrameLayout e;

    public c6(to3 to3Var, Context context, tq4 tq4Var) {
        super(context, null, tq4Var);
        this.e = to3Var;
    }

    @Override
    public final void e(or9 or9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(or9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((p40) frameLayout).J0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * cn.M(-11.0f));
                    return;
                }
                return;
            default:
                super.e(or9Var);
                ((to3) frameLayout).invalidate();
                return;
        }
    }

    public c6(p40 p40Var, Context context, z6c z6cVar, tq4 tq4Var) {
        super(context, z6cVar, tq4Var);
        this.e = p40Var;
    }
}

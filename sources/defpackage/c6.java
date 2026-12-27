package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends g6 {
    public final byte d = 0;
    public final FrameLayout e;

    public c6(oo3 oo3Var, Context context, mq4 mq4Var) {
        super(context, null, mq4Var);
        this.e = oo3Var;
    }

    @Override
    public final void g(is9 is9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.g(is9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((n40) frameLayout).J0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * an.M(-11.0f));
                    return;
                }
                return;
            default:
                super.g(is9Var);
                ((oo3) frameLayout).invalidate();
                return;
        }
    }

    public c6(n40 n40Var, Context context, krd krdVar, mq4 mq4Var) {
        super(context, krdVar, mq4Var);
        this.e = n40Var;
    }
}

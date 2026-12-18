package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends g6 {
    public final byte d = 0;
    public final FrameLayout e;

    public c6(qn3 qn3Var, Context context, pp4 pp4Var) {
        super(context, null, pp4Var);
        this.e = qn3Var;
    }

    @Override
    public final void e(wq9 wq9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(wq9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((o30) frameLayout).J0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * cm.M(-11.0f));
                    return;
                }
                return;
            default:
                super.e(wq9Var);
                ((qn3) frameLayout).invalidate();
                return;
        }
    }

    public c6(o30 o30Var, Context context, f6c f6cVar, pp4 pp4Var) {
        super(context, f6cVar, pp4Var);
        this.e = o30Var;
    }
}

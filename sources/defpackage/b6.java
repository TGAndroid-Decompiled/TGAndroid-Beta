package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class b6 extends f6 {
    public final byte d = 1;
    public final FrameLayout e;

    public b6(ql3 ql3Var, Context context, sm4 sm4Var) {
        super(context, null, sm4Var);
        this.e = ql3Var;
    }

    @Override
    public final void g(ej9 ej9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.g(ej9Var);
                float totalVisibility = getTotalVisibility();
                a6 a6Var = ((y30) frameLayout).J0;
                if (a6Var != null) {
                    a6Var.setTranslationY(totalVisibility * nm.M(-11.0f));
                    return;
                }
                return;
            default:
                super.g(ej9Var);
                ((ql3) frameLayout).invalidate();
                return;
        }
    }

    public b6(y30 y30Var, Context context, wie wieVar, sm4 sm4Var) {
        super(context, wieVar, sm4Var);
        this.e = y30Var;
    }
}

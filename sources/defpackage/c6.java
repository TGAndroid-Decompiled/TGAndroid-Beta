package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends f6 {
    public final byte d = 1;
    public final FrameLayout e;

    public c6(ui3 ui3Var, Context context, zi4 zi4Var) {
        super(context, null, zi4Var);
        this.e = ui3Var;
    }

    @Override
    public final void e(me9 me9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.e(me9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((x10) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * hl.M(-11.0f));
                    return;
                }
                return;
            default:
                super.e(me9Var);
                ((ui3) frameLayout).invalidate();
                return;
        }
    }

    public c6(x10 x10Var, Context context, trb trbVar, zi4 zi4Var) {
        super(context, trbVar, zi4Var);
        this.e = x10Var;
    }
}

package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class ta8 implements ty7, ud {
    public final byte a;
    public final sb8 b;

    public ta8(sb8 sb8Var, byte b) {
        this.a = b;
        this.b = sb8Var;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        xv5 I0 = am.I0(kbdVar, false);
        sb8 sb8Var = this.b;
        sb8Var.c0 = I0;
        bb8 bb8Var = sb8Var.h.b;
        int i = I0.a;
        int paddingTop = bb8Var.getPaddingTop();
        xv5 xv5Var = sb8Var.c0;
        bb8Var.setPadding(i, paddingTop, xv5Var.c, am.M(72.0f) + xv5Var.d);
        bb8 bb8Var2 = sb8Var.n.b;
        int i2 = sb8Var.c0.a;
        int paddingTop2 = bb8Var2.getPaddingTop();
        xv5 xv5Var2 = sb8Var.c0;
        bb8Var2.setPadding(i2, paddingTop2, xv5Var2.c, am.M(72.0f) + xv5Var2.d);
        FrameLayout frameLayout = sb8Var.Q;
        xv5 xv5Var3 = sb8Var.c0;
        frameLayout.setPadding(xv5Var3.a, 0, xv5Var3.c, xv5Var3.d);
        return kbd.b;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        sb8 sb8Var = this.b;
        switch (b) {
            case 1:
                sb8Var.finishFragment();
                return;
            default:
                sb8Var.C0();
                return;
        }
    }
}

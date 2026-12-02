package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class i88 implements lw7, md {
    public final byte a;
    public final h98 b;

    public i88(h98 h98Var, byte b) {
        this.a = b;
        this.b = h98Var;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        h98 h98Var = this.b;
        switch (b) {
            case 1:
                h98Var.finishFragment();
                return;
            default:
                h98Var.B0();
                return;
        }
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        fu5 I0 = ol.I0(e9dVar, false);
        h98 h98Var = this.b;
        h98Var.c0 = I0;
        q88 q88Var = h98Var.h.b;
        int i = I0.a;
        int paddingTop = q88Var.getPaddingTop();
        fu5 fu5Var = h98Var.c0;
        q88Var.setPadding(i, paddingTop, fu5Var.c, ol.M(72.0f) + fu5Var.d);
        q88 q88Var2 = h98Var.n.b;
        int i2 = h98Var.c0.a;
        int paddingTop2 = q88Var2.getPaddingTop();
        fu5 fu5Var2 = h98Var.c0;
        q88Var2.setPadding(i2, paddingTop2, fu5Var2.c, ol.M(72.0f) + fu5Var2.d);
        FrameLayout frameLayout = h98Var.Q;
        fu5 fu5Var3 = h98Var.c0;
        frameLayout.setPadding(fu5Var3.a, 0, fu5Var3.c, fu5Var3.d);
        return e9d.b;
    }
}

package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class q58 implements st7, fe {
    public final byte a;
    public final p68 b;

    public q58(p68 p68Var, byte b) {
        this.a = b;
        this.b = p68Var;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        gs5 H0 = hm.H0(t5dVar, false);
        p68 p68Var = this.b;
        p68Var.c0 = H0;
        y58 y58Var = p68Var.h.b;
        int i = H0.a;
        int paddingTop = y58Var.getPaddingTop();
        gs5 gs5Var = p68Var.c0;
        y58Var.setPadding(i, paddingTop, gs5Var.c, hm.L(72.0f) + gs5Var.d);
        y58 y58Var2 = p68Var.n.b;
        int i2 = p68Var.c0.a;
        int paddingTop2 = y58Var2.getPaddingTop();
        gs5 gs5Var2 = p68Var.c0;
        y58Var2.setPadding(i2, paddingTop2, gs5Var2.c, hm.L(72.0f) + gs5Var2.d);
        FrameLayout frameLayout = p68Var.Q;
        gs5 gs5Var3 = p68Var.c0;
        frameLayout.setPadding(gs5Var3.a, 0, gs5Var3.c, gs5Var3.d);
        return t5d.b;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        p68 p68Var = this.b;
        switch (b) {
            case 1:
                p68Var.finishFragment();
                return;
            default:
                p68Var.B0();
                return;
        }
    }
}

package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class si8 implements i68, wd {
    public final byte a;
    public final qj8 b;

    public si8(qj8 qj8Var, byte b) {
        this.a = b;
        this.b = qj8Var;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        u16 I0 = cm.I0(codVar, false);
        qj8 qj8Var = this.b;
        qj8Var.f0 = I0;
        aj8 aj8Var = qj8Var.h.b;
        int i = I0.a;
        int paddingTop = aj8Var.getPaddingTop();
        u16 u16Var = qj8Var.f0;
        aj8Var.setPadding(i, paddingTop, u16Var.c, cm.M(72.0f) + u16Var.d);
        aj8 aj8Var2 = qj8Var.n.b;
        int i2 = qj8Var.f0.a;
        int paddingTop2 = aj8Var2.getPaddingTop();
        u16 u16Var2 = qj8Var.f0;
        aj8Var2.setPadding(i2, paddingTop2, u16Var2.c, cm.M(72.0f) + u16Var2.d);
        FrameLayout frameLayout = qj8Var.T;
        u16 u16Var3 = qj8Var.f0;
        frameLayout.setPadding(u16Var3.a, 0, u16Var3.c, u16Var3.d);
        return cod.b;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        qj8 qj8Var = this.b;
        switch (b) {
            case 1:
                qj8Var.finishFragment();
                return;
            default:
                qj8Var.J0();
                return;
        }
    }
}

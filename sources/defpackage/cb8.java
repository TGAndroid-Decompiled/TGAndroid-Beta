package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class cb8 implements gz7, vd {
    public final byte a;
    public final bc8 b;

    public cb8(bc8 bc8Var, byte b) {
        this.a = b;
        this.b = bc8Var;
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        yv5 I0 = bm.I0(sbdVar, false);
        bc8 bc8Var = this.b;
        bc8Var.c0 = I0;
        kb8 kb8Var = bc8Var.h.b;
        int i = I0.a;
        int paddingTop = kb8Var.getPaddingTop();
        yv5 yv5Var = bc8Var.c0;
        kb8Var.setPadding(i, paddingTop, yv5Var.c, bm.M(72.0f) + yv5Var.d);
        kb8 kb8Var2 = bc8Var.n.b;
        int i2 = bc8Var.c0.a;
        int paddingTop2 = kb8Var2.getPaddingTop();
        yv5 yv5Var2 = bc8Var.c0;
        kb8Var2.setPadding(i2, paddingTop2, yv5Var2.c, bm.M(72.0f) + yv5Var2.d);
        FrameLayout frameLayout = bc8Var.Q;
        yv5 yv5Var3 = bc8Var.c0;
        frameLayout.setPadding(yv5Var3.a, 0, yv5Var3.c, yv5Var3.d);
        return sbd.b;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        bc8 bc8Var = this.b;
        switch (b) {
            case 1:
                bc8Var.finishFragment();
                return;
            default:
                bc8Var.B0();
                return;
        }
    }
}

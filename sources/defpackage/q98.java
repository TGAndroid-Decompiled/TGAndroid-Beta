package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class q98 implements ux7, nd {
    public final byte a;
    public final pa8 b;

    public q98(pa8 pa8Var, byte b) {
        this.a = b;
        this.b = pa8Var;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        nu5 I0 = pl.I0(tadVar, false);
        pa8 pa8Var = this.b;
        pa8Var.c0 = I0;
        y98 y98Var = pa8Var.h.b;
        int i = I0.a;
        int paddingTop = y98Var.getPaddingTop();
        nu5 nu5Var = pa8Var.c0;
        y98Var.setPadding(i, paddingTop, nu5Var.c, pl.M(72.0f) + nu5Var.d);
        y98 y98Var2 = pa8Var.n.b;
        int i2 = pa8Var.c0.a;
        int paddingTop2 = y98Var2.getPaddingTop();
        nu5 nu5Var2 = pa8Var.c0;
        y98Var2.setPadding(i2, paddingTop2, nu5Var2.c, pl.M(72.0f) + nu5Var2.d);
        FrameLayout frameLayout = pa8Var.Q;
        nu5 nu5Var3 = pa8Var.c0;
        frameLayout.setPadding(nu5Var3.a, 0, nu5Var3.c, nu5Var3.d);
        return tad.b;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        pa8 pa8Var = this.b;
        switch (b) {
            case 1:
                pa8Var.finishFragment();
                return;
            default:
                pa8Var.B0();
                return;
        }
    }
}

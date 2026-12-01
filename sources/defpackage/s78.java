package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class s78 implements vv7, ed {
    public final byte a;
    public final r88 b;

    public s78(r88 r88Var, byte b) {
        this.a = b;
        this.b = r88Var;
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        kt5 I0 = gl.I0(f8dVar, false);
        r88 r88Var = this.b;
        r88Var.c0 = I0;
        a88 a88Var = r88Var.h.b;
        int i = I0.a;
        int paddingTop = a88Var.getPaddingTop();
        kt5 kt5Var = r88Var.c0;
        a88Var.setPadding(i, paddingTop, kt5Var.c, gl.M(72.0f) + kt5Var.d);
        a88 a88Var2 = r88Var.n.b;
        int i2 = r88Var.c0.a;
        int paddingTop2 = a88Var2.getPaddingTop();
        kt5 kt5Var2 = r88Var.c0;
        a88Var2.setPadding(i2, paddingTop2, kt5Var2.c, gl.M(72.0f) + kt5Var2.d);
        FrameLayout frameLayout = r88Var.Q;
        kt5 kt5Var3 = r88Var.c0;
        frameLayout.setPadding(kt5Var3.a, 0, kt5Var3.c, kt5Var3.d);
        return f8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        r88 r88Var = this.b;
        switch (b) {
            case 1:
                r88Var.finishFragment();
                return;
            default:
                r88Var.B0();
                return;
        }
    }
}

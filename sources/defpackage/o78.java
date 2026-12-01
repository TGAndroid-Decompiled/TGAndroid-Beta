package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class o78 implements rv7, ed {
    public final byte a;
    public final n88 b;

    public o78(n88 n88Var, byte b) {
        this.a = b;
        this.b = n88Var;
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        kt5 I0 = gl.I0(b8dVar, false);
        n88 n88Var = this.b;
        n88Var.c0 = I0;
        w78 w78Var = n88Var.h.b;
        int i = I0.a;
        int paddingTop = w78Var.getPaddingTop();
        kt5 kt5Var = n88Var.c0;
        w78Var.setPadding(i, paddingTop, kt5Var.c, gl.M(72.0f) + kt5Var.d);
        w78 w78Var2 = n88Var.n.b;
        int i2 = n88Var.c0.a;
        int paddingTop2 = w78Var2.getPaddingTop();
        kt5 kt5Var2 = n88Var.c0;
        w78Var2.setPadding(i2, paddingTop2, kt5Var2.c, gl.M(72.0f) + kt5Var2.d);
        FrameLayout frameLayout = n88Var.Q;
        kt5 kt5Var3 = n88Var.c0;
        frameLayout.setPadding(kt5Var3.a, 0, kt5Var3.c, kt5Var3.d);
        return b8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        n88 n88Var = this.b;
        switch (b) {
            case 1:
                n88Var.finishFragment();
                return;
            default:
                n88Var.A0();
                return;
        }
    }
}

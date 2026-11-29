package defpackage;

import android.view.View;
public final class aj1 implements View.OnClickListener {
    public final byte a;
    public final gj1 b;

    public aj1(gj1 gj1Var, byte b) {
        this.a = b;
        this.b = gj1Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = true;
        gj1 gj1Var = this.b;
        switch (b) {
            case 0:
                gj1Var.h0(view);
                return;
            case 1:
                up5 up5Var = gj1Var.x;
                if (gj1Var.E == null) {
                    z = false;
                }
                up5Var.n(z, new xi1(gj1Var, (byte) 2), new o1(gj1Var, (byte) 11), 0);
                gj1Var.L.H(0);
                gj1Var.L.K(43);
                gj1Var.n.d();
                return;
            case 2:
                if (!gj1Var.l0) {
                    gj1Var.l0();
                    return;
                } else if (gj1Var.c0) {
                    gj1Var.c0 = false;
                    gj1Var.n0();
                    return;
                } else {
                    return;
                }
            default:
                if (!gj1Var.c0) {
                    gj1Var.c0 = true;
                    gj1Var.n0();
                    return;
                }
                return;
        }
    }
}

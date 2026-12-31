package defpackage;

import android.view.View;
public final class j16 implements View.OnClickListener {
    public final byte a;
    public final j26 b;

    public j16(j26 j26Var, byte b) {
        this.a = b;
        this.b = j26Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        j26 j26Var = this.b;
        switch (b) {
            case 0:
                if (j26Var.x0) {
                    j26Var.n0(null, true);
                    return;
                } else {
                    j26Var.y0(0);
                    return;
                }
            case 1:
                int i = j26Var.K0;
                j26Var.y0(1);
                j26Var.postDelayed(new n16(j26Var, (byte) 1), 350L);
                y16 y16Var = new y16(j26Var, j26Var.getContext(), j26Var.v1);
                j26Var.F1 = y16Var;
                y16Var.x1 = new q16(j26Var);
                y16Var.E0(new u12(j26Var, (byte) 4));
                y16Var.setOnDismissListener(new s16(j26Var, y16Var, i, (byte) 0));
                y16Var.show();
                j26Var.k0(true);
                return;
            case 2:
                j26Var.a0();
                o8 o8Var = j26Var.w1;
                if (o8Var != null && o8Var.isShowing()) {
                    j26Var.w1.d(true);
                    return;
                }
                return;
            case 3:
                j26Var.h0();
                return;
            default:
                j26Var.y0(2);
                if (!(j26Var.w0 instanceof rse)) {
                    j26Var.Z(true);
                    return;
                }
                return;
        }
    }
}

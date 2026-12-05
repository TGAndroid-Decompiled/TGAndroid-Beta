package defpackage;

import android.view.View;
public final class d26 implements View.OnClickListener {
    public final byte a;
    public final d36 b;

    public d26(d36 d36Var, byte b) {
        this.a = b;
        this.b = d36Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        d36 d36Var = this.b;
        switch (b) {
            case 0:
                if (d36Var.N0) {
                    d36Var.v0(null, true);
                    return;
                } else {
                    d36Var.G0(0);
                    return;
                }
            case 1:
                int i = d36Var.a1;
                d36Var.G0(1);
                d36Var.postDelayed(new h26(d36Var, (byte) 1), 350L);
                r26 r26Var = new r26(d36Var, d36Var.getContext(), d36Var.K1);
                d36Var.U1 = r26Var;
                r26Var.u1 = new k26(d36Var);
                r26Var.E0(new y22(d36Var, (byte) 4));
                r26Var.setOnDismissListener(new m26(d36Var, r26Var, i, (byte) 0));
                r26Var.show();
                d36Var.s0(true);
                return;
            case 2:
                d36Var.i0();
                n8 n8Var = d36Var.L1;
                if (n8Var != null && n8Var.isShowing()) {
                    d36Var.L1.d(true);
                    return;
                }
                return;
            case 3:
                d36Var.p0();
                return;
            default:
                d36Var.G0(2);
                if (!(d36Var.M0 instanceof dtb)) {
                    d36Var.h0(true);
                    return;
                }
                return;
        }
    }
}

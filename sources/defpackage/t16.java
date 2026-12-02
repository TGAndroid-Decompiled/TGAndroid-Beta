package defpackage;

import android.view.View;
public final class t16 implements View.OnClickListener {
    public final byte a;
    public final t26 b;

    public t16(t26 t26Var, byte b) {
        this.a = b;
        this.b = t26Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        t26 t26Var = this.b;
        switch (b) {
            case 0:
                if (t26Var.N0) {
                    t26Var.v0(null, true);
                    return;
                } else {
                    t26Var.G0(0);
                    return;
                }
            case 1:
                int i = t26Var.a1;
                t26Var.G0(1);
                t26Var.postDelayed(new x16(t26Var, (byte) 1), 350L);
                h26 h26Var = new h26(t26Var, t26Var.getContext(), t26Var.K1);
                t26Var.U1 = h26Var;
                h26Var.u1 = new a26(t26Var);
                h26Var.E0(new y22(t26Var, (byte) 4));
                h26Var.setOnDismissListener(new c26(t26Var, h26Var, i, (byte) 0));
                h26Var.show();
                t26Var.s0(true);
                return;
            case 2:
                t26Var.i0();
                m8 m8Var = t26Var.L1;
                if (m8Var != null && m8Var.isShowing()) {
                    t26Var.L1.d(true);
                    return;
                }
                return;
            case 3:
                t26Var.p0();
                return;
            default:
                t26Var.G0(2);
                if (!(t26Var.M0 instanceof qrb)) {
                    t26Var.h0(true);
                    return;
                }
                return;
        }
    }
}

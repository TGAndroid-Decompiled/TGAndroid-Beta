package defpackage;

import android.view.View;
public final class s16 implements View.OnClickListener {
    public final byte a;
    public final s26 b;

    public s16(s26 s26Var, byte b) {
        this.a = b;
        this.b = s26Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        s26 s26Var = this.b;
        switch (b) {
            case 0:
                if (s26Var.N0) {
                    s26Var.v0(null, true);
                    return;
                } else {
                    s26Var.G0(0);
                    return;
                }
            case 1:
                int i = s26Var.a1;
                s26Var.G0(1);
                s26Var.postDelayed(new w16(s26Var, (byte) 1), 350L);
                g26 g26Var = new g26(s26Var, s26Var.getContext(), s26Var.K1);
                s26Var.U1 = g26Var;
                g26Var.u1 = new z16(s26Var);
                g26Var.E0(new y22(s26Var, (byte) 4));
                g26Var.setOnDismissListener(new b26(s26Var, g26Var, i, (byte) 0));
                g26Var.show();
                s26Var.s0(true);
                return;
            case 2:
                s26Var.i0();
                m8 m8Var = s26Var.L1;
                if (m8Var != null && m8Var.isShowing()) {
                    s26Var.L1.d(true);
                    return;
                }
                return;
            case 3:
                s26Var.p0();
                return;
            default:
                s26Var.G0(2);
                if (!(s26Var.M0 instanceof prb)) {
                    s26Var.h0(true);
                    return;
                }
                return;
        }
    }
}

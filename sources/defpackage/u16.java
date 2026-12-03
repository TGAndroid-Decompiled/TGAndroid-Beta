package defpackage;

import android.view.View;
public final class u16 implements View.OnClickListener {
    public final byte a;
    public final u26 b;

    public u16(u26 u26Var, byte b) {
        this.a = b;
        this.b = u26Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        u26 u26Var = this.b;
        switch (b) {
            case 0:
                if (u26Var.N0) {
                    u26Var.v0(null, true);
                    return;
                } else {
                    u26Var.G0(0);
                    return;
                }
            case 1:
                int i = u26Var.a1;
                u26Var.G0(1);
                u26Var.postDelayed(new y16(u26Var, (byte) 1), 350L);
                i26 i26Var = new i26(u26Var, u26Var.getContext(), u26Var.K1);
                u26Var.U1 = i26Var;
                i26Var.u1 = new b26(u26Var);
                i26Var.E0(new z22(u26Var, (byte) 4));
                i26Var.setOnDismissListener(new d26(u26Var, i26Var, i, (byte) 0));
                i26Var.show();
                u26Var.s0(true);
                return;
            case 2:
                u26Var.i0();
                m8 m8Var = u26Var.L1;
                if (m8Var != null && m8Var.isShowing()) {
                    u26Var.L1.d(true);
                    return;
                }
                return;
            case 3:
                u26Var.p0();
                return;
            default:
                u26Var.G0(2);
                if (!(u26Var.M0 instanceof qrb)) {
                    u26Var.h0(true);
                    return;
                }
                return;
        }
    }
}

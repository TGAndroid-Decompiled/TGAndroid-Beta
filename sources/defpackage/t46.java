package defpackage;

import android.view.View;
public final class t46 implements View.OnClickListener {
    public final byte a;
    public final t56 b;

    public t46(t56 t56Var, byte b) {
        this.a = b;
        this.b = t56Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        t56 t56Var = this.b;
        switch (b) {
            case 0:
                if (t56Var.x0) {
                    t56Var.n0(null, true);
                    return;
                } else {
                    t56Var.y0(0);
                    return;
                }
            case 1:
                int i = t56Var.K0;
                t56Var.y0(1);
                t56Var.postDelayed(new x46(t56Var, (byte) 1), 350L);
                i56 i56Var = new i56(t56Var, t56Var.getContext(), t56Var.v1);
                t56Var.F1 = i56Var;
                i56Var.x1 = new a56(t56Var);
                i56Var.F0(new x22(t56Var, (byte) 4));
                i56Var.setOnDismissListener(new c56(t56Var, i56Var, i, (byte) 0));
                i56Var.show();
                t56Var.k0(true);
                return;
            case 2:
                t56Var.a0();
                m8 m8Var = t56Var.w1;
                if (m8Var != null && m8Var.isShowing()) {
                    t56Var.w1.d(true);
                    return;
                }
                return;
            case 3:
                t56Var.h0();
                return;
            default:
                t56Var.y0(2);
                if (!(t56Var.w0 instanceof tge)) {
                    t56Var.Z(true);
                    return;
                }
                return;
        }
    }
}

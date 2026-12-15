package defpackage;

import android.view.View;
public final class k46 implements View.OnClickListener {
    public final byte a;
    public final k56 b;

    public k46(k56 k56Var, byte b) {
        this.a = b;
        this.b = k56Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        k56 k56Var = this.b;
        switch (b) {
            case 0:
                if (k56Var.u0) {
                    k56Var.n0(null, true);
                    return;
                } else {
                    k56Var.y0(0);
                    return;
                }
            case 1:
                int i = k56Var.H0;
                k56Var.y0(1);
                k56Var.postDelayed(new o46(k56Var, (byte) 1), 350L);
                y46 y46Var = new y46(k56Var, k56Var.getContext(), k56Var.r1);
                k56Var.B1 = y46Var;
                y46Var.u1 = new r46(k56Var);
                y46Var.E0(new d32(k56Var, (byte) 4));
                y46Var.setOnDismissListener(new t46(k56Var, y46Var, i, (byte) 0));
                y46Var.show();
                k56Var.k0(true);
                return;
            case 2:
                k56Var.a0();
                o8 o8Var = k56Var.s1;
                if (o8Var != null && o8Var.isShowing()) {
                    k56Var.s1.d(true);
                    return;
                }
                return;
            case 3:
                k56Var.h0();
                return;
            default:
                k56Var.y0(2);
                if (!(k56Var.t0 instanceof yvb)) {
                    k56Var.Z(true);
                    return;
                }
                return;
        }
    }
}

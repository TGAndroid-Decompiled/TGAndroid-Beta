package defpackage;

import android.view.View;
public final class h46 implements View.OnClickListener {
    public final byte a;
    public final h56 b;

    public h46(h56 h56Var, byte b) {
        this.a = b;
        this.b = h56Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h56 h56Var = this.b;
        switch (b) {
            case 0:
                if (h56Var.u0) {
                    h56Var.n0(null, true);
                    return;
                } else {
                    h56Var.y0(0);
                    return;
                }
            case 1:
                int i = h56Var.H0;
                h56Var.y0(1);
                h56Var.postDelayed(new l46(h56Var, (byte) 1), 350L);
                v46 v46Var = new v46(h56Var, h56Var.getContext(), h56Var.r1);
                h56Var.B1 = v46Var;
                v46Var.u1 = new o46(h56Var);
                v46Var.E0(new d32(h56Var, (byte) 4));
                v46Var.setOnDismissListener(new q46(h56Var, v46Var, i, (byte) 0));
                v46Var.show();
                h56Var.k0(true);
                return;
            case 2:
                h56Var.a0();
                o8 o8Var = h56Var.s1;
                if (o8Var != null && o8Var.isShowing()) {
                    h56Var.s1.d(true);
                    return;
                }
                return;
            case 3:
                h56Var.h0();
                return;
            default:
                h56Var.y0(2);
                if (!(h56Var.t0 instanceof pvb)) {
                    h56Var.Z(true);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class n36 implements View.OnClickListener {
    public final byte a;
    public final o46 b;

    public n36(o46 o46Var, byte b) {
        this.a = b;
        this.b = o46Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        o46 o46Var = this.b;
        switch (b) {
            case 0:
                if (o46Var.t0) {
                    o46Var.n0(null, true);
                    return;
                } else {
                    o46Var.y0(0);
                    return;
                }
            case 1:
                int i = o46Var.G0;
                o46Var.y0(1);
                o46Var.postDelayed(new r36(o46Var, (byte) 1), 350L);
                b46 b46Var = new b46(o46Var, o46Var.getContext(), o46Var.q1);
                o46Var.A1 = b46Var;
                b46Var.u1 = new u36(o46Var);
                b46Var.E0(new h32(o46Var, (byte) 4));
                b46Var.setOnDismissListener(new w36(o46Var, b46Var, i, (byte) 0));
                b46Var.show();
                o46Var.k0(true);
                return;
            case 2:
                o46Var.a0();
                o8 o8Var = o46Var.r1;
                if (o8Var != null && o8Var.isShowing()) {
                    o46Var.r1.d(true);
                    return;
                }
                return;
            case 3:
                o46Var.h0();
                return;
            default:
                o46Var.y0(2);
                if (!(o46Var.s0 instanceof gub)) {
                    o46Var.Z(true);
                    return;
                }
                return;
        }
    }
}

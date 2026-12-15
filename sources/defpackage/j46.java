package defpackage;

import android.view.View;
public final class j46 implements View.OnClickListener {
    public final byte a;
    public final j56 b;

    public j46(j56 j56Var, byte b) {
        this.a = b;
        this.b = j56Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        j56 j56Var = this.b;
        switch (b) {
            case 0:
                if (j56Var.u0) {
                    j56Var.n0(null, true);
                    return;
                } else {
                    j56Var.y0(0);
                    return;
                }
            case 1:
                int i = j56Var.H0;
                j56Var.y0(1);
                j56Var.postDelayed(new n46(j56Var, (byte) 1), 350L);
                x46 x46Var = new x46(j56Var, j56Var.getContext(), j56Var.r1);
                j56Var.B1 = x46Var;
                x46Var.u1 = new q46(j56Var);
                x46Var.E0(new d32(j56Var, (byte) 4));
                x46Var.setOnDismissListener(new s46(j56Var, x46Var, i, (byte) 0));
                x46Var.show();
                j56Var.k0(true);
                return;
            case 2:
                j56Var.a0();
                o8 o8Var = j56Var.s1;
                if (o8Var != null && o8Var.isShowing()) {
                    j56Var.s1.d(true);
                    return;
                }
                return;
            case 3:
                j56Var.h0();
                return;
            default:
                j56Var.y0(2);
                if (!(j56Var.t0 instanceof wvb)) {
                    j56Var.Z(true);
                    return;
                }
                return;
        }
    }
}

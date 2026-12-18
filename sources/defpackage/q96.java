package defpackage;

import android.view.View;
public final class q96 implements View.OnClickListener {
    public final byte a;
    public final ra6 b;

    public q96(ra6 ra6Var, byte b) {
        this.a = b;
        this.b = ra6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ra6 ra6Var = this.b;
        switch (b) {
            case 0:
                if (ra6Var.x0) {
                    ra6Var.n0(null, true);
                    return;
                } else {
                    ra6Var.y0(0);
                    return;
                }
            case 1:
                int i = ra6Var.K0;
                ra6Var.y0(1);
                ra6Var.postDelayed(new u96(ra6Var, (byte) 1), 350L);
                ea6 ea6Var = new ea6(ra6Var, ra6Var.getContext(), ra6Var.u1);
                ra6Var.E1 = ea6Var;
                ea6Var.x1 = new x96(ra6Var);
                ea6Var.E0(new f42(ra6Var, (byte) 4));
                ea6Var.setOnDismissListener(new z96(ra6Var, ea6Var, i, (byte) 0));
                ea6Var.show();
                ra6Var.k0(true);
                return;
            case 2:
                ra6Var.a0();
                o8 o8Var = ra6Var.v1;
                if (o8Var != null && o8Var.isShowing()) {
                    ra6Var.v1.d(true);
                    return;
                }
                return;
            case 3:
                ra6Var.h0();
                return;
            default:
                ra6Var.y0(2);
                if (!(ra6Var.w0 instanceof b4c)) {
                    ra6Var.Z(true);
                    return;
                }
                return;
        }
    }
}

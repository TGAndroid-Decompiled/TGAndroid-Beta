package defpackage;

import android.view.View;
public final class qa6 implements View.OnClickListener {
    public final byte a;
    public final rb6 b;

    public qa6(rb6 rb6Var, byte b) {
        this.a = b;
        this.b = rb6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rb6 rb6Var = this.b;
        switch (b) {
            case 0:
                if (rb6Var.x0) {
                    rb6Var.o0(null, true);
                    return;
                } else {
                    rb6Var.z0(0);
                    return;
                }
            case 1:
                int i = rb6Var.K0;
                rb6Var.z0(1);
                rb6Var.postDelayed(new ua6(rb6Var, (byte) 1), 350L);
                fb6 fb6Var = new fb6(rb6Var, rb6Var.getContext(), rb6Var.v1);
                rb6Var.F1 = fb6Var;
                fb6Var.x1 = new xa6(rb6Var);
                fb6Var.F0(new v42(rb6Var, (byte) 4));
                fb6Var.setOnDismissListener(new za6(rb6Var, fb6Var, i, (byte) 0));
                fb6Var.show();
                rb6Var.l0(true);
                return;
            case 2:
                rb6Var.a0();
                o8 o8Var = rb6Var.w1;
                if (o8Var != null && o8Var.isShowing()) {
                    rb6Var.w1.d(true);
                    return;
                }
                return;
            case 3:
                rb6Var.i0();
                return;
            default:
                rb6Var.z0(2);
                if (!(rb6Var.w0 instanceof hpd)) {
                    rb6Var.Z(true);
                    return;
                }
                return;
        }
    }
}

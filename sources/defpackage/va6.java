package defpackage;

import android.view.View;
public final class va6 implements View.OnClickListener {
    public final byte a;
    public final wb6 b;

    public va6(wb6 wb6Var, byte b) {
        this.a = b;
        this.b = wb6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                if (wb6Var.x0) {
                    wb6Var.o0(null, true);
                    return;
                } else {
                    wb6Var.z0(0);
                    return;
                }
            case 1:
                int i = wb6Var.K0;
                wb6Var.z0(1);
                wb6Var.postDelayed(new za6(wb6Var, (byte) 1), 350L);
                kb6 kb6Var = new kb6(wb6Var, wb6Var.getContext(), wb6Var.v1);
                wb6Var.F1 = kb6Var;
                kb6Var.x1 = new cb6(wb6Var);
                kb6Var.F0(new a52(wb6Var, (byte) 4));
                kb6Var.setOnDismissListener(new eb6(wb6Var, kb6Var, i, (byte) 0));
                kb6Var.show();
                wb6Var.l0(true);
                return;
            case 2:
                wb6Var.a0();
                o8 o8Var = wb6Var.w1;
                if (o8Var != null && o8Var.isShowing()) {
                    wb6Var.w1.d(true);
                    return;
                }
                return;
            case 3:
                wb6Var.i0();
                return;
            default:
                wb6Var.z0(2);
                if (!(wb6Var.w0 instanceof w4c)) {
                    wb6Var.Z(true);
                    return;
                }
                return;
        }
    }
}

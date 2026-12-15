package defpackage;

import android.view.View;
public final class ub6 implements View.OnClickListener {
    public final byte a;
    public final cc6 b;

    public ub6(cc6 cc6Var, byte b) {
        this.a = b;
        this.b = cc6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cc6 cc6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = cc6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                cc6Var.r.a();
                return;
            case 1:
                cc6Var.g();
                return;
            case 2:
                o8 o8Var2 = cc6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                cc6Var.d();
                return;
            default:
                cc6Var.r.g();
                return;
        }
    }
}

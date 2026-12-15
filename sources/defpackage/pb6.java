package defpackage;

import android.view.View;
public final class pb6 implements View.OnClickListener {
    public final byte a;
    public final xb6 b;

    public pb6(xb6 xb6Var, byte b) {
        this.a = b;
        this.b = xb6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xb6 xb6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = xb6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                xb6Var.r.a();
                return;
            case 1:
                xb6Var.g();
                return;
            case 2:
                o8 o8Var2 = xb6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                xb6Var.d();
                return;
            default:
                xb6Var.r.g();
                return;
        }
    }
}

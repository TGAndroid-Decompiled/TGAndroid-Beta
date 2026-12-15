package defpackage;

import android.view.View;
public final class rb6 implements View.OnClickListener {
    public final byte a;
    public final zb6 b;

    public rb6(zb6 zb6Var, byte b) {
        this.a = b;
        this.b = zb6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zb6 zb6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = zb6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                zb6Var.r.a();
                return;
            case 1:
                zb6Var.g();
                return;
            case 2:
                o8 o8Var2 = zb6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                zb6Var.d();
                return;
            default:
                zb6Var.r.g();
                return;
        }
    }
}

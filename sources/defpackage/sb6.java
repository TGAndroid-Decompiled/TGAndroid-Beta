package defpackage;

import android.view.View;
public final class sb6 implements View.OnClickListener {
    public final byte a;
    public final ac6 b;

    public sb6(ac6 ac6Var, byte b) {
        this.a = b;
        this.b = ac6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ac6 ac6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = ac6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                ac6Var.r.a();
                return;
            case 1:
                ac6Var.g();
                return;
            case 2:
                o8 o8Var2 = ac6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                ac6Var.d();
                return;
            default:
                ac6Var.r.g();
                return;
        }
    }
}

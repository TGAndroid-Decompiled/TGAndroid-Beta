package defpackage;

import android.view.View;
public final class fi6 implements View.OnClickListener {
    public final byte a;
    public final ni6 b;

    public fi6(ni6 ni6Var, byte b) {
        this.a = b;
        this.b = ni6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ni6 ni6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = ni6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                ni6Var.r.a();
                return;
            case 1:
                ni6Var.g();
                return;
            case 2:
                o8 o8Var2 = ni6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                ni6Var.d();
                return;
            default:
                ni6Var.r.e();
                return;
        }
    }
}

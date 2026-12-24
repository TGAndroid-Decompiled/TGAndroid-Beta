package defpackage;

import android.view.View;
public final class hi6 implements View.OnClickListener {
    public final byte a;
    public final pi6 b;

    public hi6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = pi6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                pi6Var.r.a();
                return;
            case 1:
                pi6Var.g();
                return;
            case 2:
                o8 o8Var2 = pi6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                pi6Var.d();
                return;
            default:
                pi6Var.r.e();
                return;
        }
    }
}

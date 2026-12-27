package defpackage;

import android.view.View;
public final class bi6 implements View.OnClickListener {
    public final byte a;
    public final ji6 b;

    public bi6(ji6 ji6Var, byte b) {
        this.a = b;
        this.b = ji6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ji6 ji6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = ji6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                ji6Var.r.a();
                return;
            case 1:
                ji6Var.g();
                return;
            case 2:
                o8 o8Var2 = ji6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                ji6Var.d();
                return;
            default:
                ji6Var.r.e();
                return;
        }
    }
}

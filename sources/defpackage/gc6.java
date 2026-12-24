package defpackage;

import android.view.View;
public final class gc6 implements View.OnClickListener {
    public final byte a;
    public final oc6 b;

    public gc6(oc6 oc6Var, byte b) {
        this.a = b;
        this.b = oc6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        oc6 oc6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = oc6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                oc6Var.r.a();
                return;
            case 1:
                oc6Var.g();
                return;
            case 2:
                o8 o8Var2 = oc6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                oc6Var.d();
                return;
            default:
                oc6Var.r.f();
                return;
        }
    }
}

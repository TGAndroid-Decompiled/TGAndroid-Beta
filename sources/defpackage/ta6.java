package defpackage;

import android.view.View;
public final class ta6 implements View.OnClickListener {
    public final byte a;
    public final bb6 b;

    public ta6(bb6 bb6Var, byte b) {
        this.a = b;
        this.b = bb6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bb6 bb6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = bb6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                bb6Var.r.a();
                return;
            case 1:
                bb6Var.g();
                return;
            case 2:
                o8 o8Var2 = bb6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                bb6Var.d();
                return;
            default:
                bb6Var.r.f();
                return;
        }
    }
}

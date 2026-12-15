package defpackage;

import android.view.View;
public final class q17 implements View.OnClickListener {
    public final byte a;
    public final a27 b;

    public q17(a27 a27Var, byte b) {
        this.a = b;
        this.b = a27Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        a27 a27Var = this.b;
        switch (b) {
            case 0:
                a27Var.dismiss();
                return;
            default:
                if (a27Var.r.g()) {
                    a27Var.f.getClass();
                    o27.j(2);
                }
                a27Var.dismiss();
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class p90 implements View.OnClickListener {
    public final byte a;
    public final d09 b;

    public p90(d09 d09Var, byte b) {
        this.a = b;
        this.b = d09Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        d09 d09Var = this.b;
        switch (b) {
            case 0:
                d09Var.b(true);
                return;
            case 1:
                d09Var.b(true);
                return;
            case 2:
                d09Var.b(true);
                return;
            default:
                d09Var.b(true);
                return;
        }
    }
}

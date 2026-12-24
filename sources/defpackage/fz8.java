package defpackage;

import android.view.View;
public final class fz8 implements View.OnClickListener {
    public final byte a;
    public final g76 b;

    public fz8(g76 g76Var, byte b) {
        this.a = b;
        this.b = g76Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                w51.e();
                g76Var.s();
                return;
            default:
                w51.e();
                g76Var.s();
                return;
        }
    }
}

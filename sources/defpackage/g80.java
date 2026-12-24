package defpackage;

import android.view.View;
public final class g80 implements View.OnClickListener {
    public final byte a;
    public final tt8 b;

    public g80(tt8 tt8Var, byte b) {
        this.a = b;
        this.b = tt8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tt8 tt8Var = this.b;
        switch (b) {
            case 0:
                tt8Var.b(true);
                return;
            case 1:
                tt8Var.b(true);
                return;
            case 2:
                tt8Var.b(true);
                return;
            default:
                tt8Var.b(true);
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class r90 implements View.OnClickListener {
    public final byte a;
    public final h09 b;

    public r90(h09 h09Var, byte b) {
        this.a = b;
        this.b = h09Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h09 h09Var = this.b;
        switch (b) {
            case 0:
                h09Var.b(true);
                return;
            case 1:
                h09Var.b(true);
                return;
            case 2:
                h09Var.b(true);
                return;
            default:
                h09Var.b(true);
                return;
        }
    }
}

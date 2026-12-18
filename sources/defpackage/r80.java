package defpackage;

import android.view.View;
public final class r80 implements View.OnClickListener {
    public final byte a;
    public final uy8 b;

    public r80(uy8 uy8Var, byte b) {
        this.a = b;
        this.b = uy8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        uy8 uy8Var = this.b;
        switch (b) {
            case 0:
                uy8Var.b(true);
                return;
            case 1:
                uy8Var.b(true);
                return;
            case 2:
                uy8Var.b(true);
                return;
            default:
                uy8Var.b(true);
                return;
        }
    }
}

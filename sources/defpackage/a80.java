package defpackage;

import android.view.View;
public final class a80 implements View.OnClickListener {
    public final byte a;
    public final cq8 b;

    public a80(cq8 cq8Var, byte b) {
        this.a = b;
        this.b = cq8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cq8 cq8Var = this.b;
        switch (b) {
            case 0:
                cq8Var.b(true);
                return;
            case 1:
                cq8Var.b(true);
                return;
            case 2:
                cq8Var.b(true);
                return;
            default:
                cq8Var.b(true);
                return;
        }
    }
}

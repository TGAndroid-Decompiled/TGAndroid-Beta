package defpackage;

import android.view.View;
public final class u05 implements View.OnClickListener {
    public final byte a;
    public final w05 b;

    public u05(w05 w05Var, byte b) {
        this.a = b;
        this.b = w05Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        w05 w05Var = this.b;
        switch (b) {
            case 0:
                w05Var.c(null);
                return;
            default:
                w05Var.d();
                return;
        }
    }
}

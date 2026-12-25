package defpackage;

import android.view.View;
public final class u65 implements View.OnClickListener {
    public final byte a;
    public final w65 b;

    public u65(w65 w65Var, byte b) {
        this.a = b;
        this.b = w65Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        w65 w65Var = this.b;
        switch (b) {
            case 0:
                w65Var.c(null);
                return;
            default:
                w65Var.d();
                return;
        }
    }
}

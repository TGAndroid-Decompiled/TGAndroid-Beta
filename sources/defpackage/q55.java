package defpackage;

import android.view.View;
public final class q55 implements View.OnClickListener {
    public final byte a;
    public final s55 b;

    public q55(s55 s55Var, byte b) {
        this.a = b;
        this.b = s55Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        s55 s55Var = this.b;
        switch (b) {
            case 0:
                s55Var.c(null);
                return;
            default:
                s55Var.d();
                return;
        }
    }
}

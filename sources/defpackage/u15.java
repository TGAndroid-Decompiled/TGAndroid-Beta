package defpackage;

import android.view.View;
public final class u15 implements View.OnClickListener {
    public final byte a;
    public final y15 b;
    public final Runnable c;

    public u15(y15 y15Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = y15Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        y15 y15Var = this.b;
        switch (b) {
            case 0:
                y15Var.c(runnable);
                return;
            default:
                y15Var.c(runnable);
                return;
        }
    }
}

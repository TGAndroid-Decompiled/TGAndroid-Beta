package defpackage;

import android.view.View;
public final class o55 implements View.OnClickListener {
    public final byte a;
    public final s55 b;
    public final Runnable c;

    public o55(s55 s55Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = s55Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        s55 s55Var = this.b;
        switch (b) {
            case 0:
                s55Var.c(runnable);
                return;
            default:
                s55Var.c(runnable);
                return;
        }
    }
}

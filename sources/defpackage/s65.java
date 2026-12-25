package defpackage;

import android.view.View;
public final class s65 implements View.OnClickListener {
    public final byte a;
    public final w65 b;
    public final Runnable c;

    public s65(w65 w65Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = w65Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        w65 w65Var = this.b;
        switch (b) {
            case 0:
                w65Var.c(runnable);
                return;
            default:
                w65Var.c(runnable);
                return;
        }
    }
}

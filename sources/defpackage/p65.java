package defpackage;

import android.view.View;
public final class p65 implements View.OnClickListener {
    public final byte a;
    public final t65 b;
    public final Runnable c;

    public p65(t65 t65Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = t65Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        t65 t65Var = this.b;
        switch (b) {
            case 0:
                t65Var.c(runnable);
                return;
            default:
                t65Var.c(runnable);
                return;
        }
    }
}

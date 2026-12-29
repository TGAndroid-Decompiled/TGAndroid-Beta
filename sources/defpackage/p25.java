package defpackage;

import android.view.View;
public final class p25 implements View.OnClickListener {
    public final byte a;
    public final t25 b;
    public final Runnable c;

    public p25(t25 t25Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = t25Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        t25 t25Var = this.b;
        switch (b) {
            case 0:
                t25Var.c(runnable);
                return;
            default:
                t25Var.c(runnable);
                return;
        }
    }
}

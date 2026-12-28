package defpackage;

import android.view.View;
public final class o25 implements View.OnClickListener {
    public final byte a;
    public final s25 b;
    public final Runnable c;

    public o25(s25 s25Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = s25Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        s25 s25Var = this.b;
        switch (b) {
            case 0:
                s25Var.c(runnable);
                return;
            default:
                s25Var.c(runnable);
                return;
        }
    }
}

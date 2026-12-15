package defpackage;

import android.view.View;
public final class k15 implements View.OnClickListener {
    public final byte a;
    public final o15 b;
    public final Runnable c;

    public k15(o15 o15Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = o15Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        o15 o15Var = this.b;
        switch (b) {
            case 0:
                o15Var.c(runnable);
                return;
            default:
                o15Var.c(runnable);
                return;
        }
    }
}

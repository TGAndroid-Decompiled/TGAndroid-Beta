package defpackage;

import android.view.View;
public final class l15 implements View.OnClickListener {
    public final byte a;
    public final p15 b;
    public final Runnable c;

    public l15(p15 p15Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = p15Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        p15 p15Var = this.b;
        switch (b) {
            case 0:
                p15Var.c(runnable);
                return;
            default:
                p15Var.c(runnable);
                return;
        }
    }
}

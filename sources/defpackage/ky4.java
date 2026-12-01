package defpackage;

import android.view.View;
public final class ky4 implements View.OnClickListener {
    public final byte a;
    public final oy4 b;
    public final Runnable c;

    public ky4(oy4 oy4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = oy4Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        oy4 oy4Var = this.b;
        switch (b) {
            case 0:
                oy4Var.c(runnable);
                return;
            default:
                oy4Var.c(runnable);
                return;
        }
    }
}

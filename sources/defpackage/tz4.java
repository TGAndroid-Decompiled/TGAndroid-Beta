package defpackage;

import android.view.View;
public final class tz4 implements View.OnClickListener {
    public final byte a;
    public final xz4 b;
    public final Runnable c;

    public tz4(xz4 xz4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = xz4Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        xz4 xz4Var = this.b;
        switch (b) {
            case 0:
                xz4Var.c(runnable);
                return;
            default:
                xz4Var.c(runnable);
                return;
        }
    }
}

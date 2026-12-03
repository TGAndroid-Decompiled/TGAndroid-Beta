package defpackage;

import android.view.View;
public final class fz4 implements View.OnClickListener {
    public final byte a;
    public final jz4 b;
    public final Runnable c;

    public fz4(jz4 jz4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = jz4Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        jz4 jz4Var = this.b;
        switch (b) {
            case 0:
                jz4Var.c(runnable);
                return;
            default:
                jz4Var.c(runnable);
                return;
        }
    }
}

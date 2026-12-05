package defpackage;

import android.view.View;
public final class nz4 implements View.OnClickListener {
    public final byte a;
    public final rz4 b;
    public final Runnable c;

    public nz4(rz4 rz4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = rz4Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                rz4Var.c(runnable);
                return;
            default:
                rz4Var.c(runnable);
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class dz4 implements View.OnClickListener {
    public final byte a;
    public final hz4 b;
    public final Runnable c;

    public dz4(hz4 hz4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = hz4Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        hz4 hz4Var = this.b;
        switch (b) {
            case 0:
                hz4Var.c(runnable);
                return;
            default:
                hz4Var.c(runnable);
                return;
        }
    }
}

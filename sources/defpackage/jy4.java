package defpackage;

import android.view.View;
public final class jy4 implements View.OnClickListener {
    public final byte a;
    public final ny4 b;
    public final Runnable c;

    public jy4(ny4 ny4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ny4Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ny4 ny4Var = this.b;
        switch (b) {
            case 0:
                ny4Var.c(runnable);
                return;
            default:
                ny4Var.c(runnable);
                return;
        }
    }
}

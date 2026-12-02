package defpackage;

import android.view.View;
public final class ez4 implements View.OnClickListener {
    public final byte a;
    public final iz4 b;
    public final Runnable c;

    public ez4(iz4 iz4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = iz4Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        iz4 iz4Var = this.b;
        switch (b) {
            case 0:
                iz4Var.c(runnable);
                return;
            default:
                iz4Var.c(runnable);
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class sw4 implements View.OnClickListener {
    public final byte a;
    public final ww4 b;
    public final Runnable c;

    public sw4(ww4 ww4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ww4Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ww4 ww4Var = this.b;
        switch (b) {
            case 0:
                ww4Var.c(runnable);
                return;
            default:
                ww4Var.c(runnable);
                return;
        }
    }
}

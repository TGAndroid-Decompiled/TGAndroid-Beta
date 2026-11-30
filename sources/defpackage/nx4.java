package defpackage;

import android.view.View;
public final class nx4 implements View.OnClickListener {
    public final byte a;
    public final rx4 b;
    public final Runnable c;

    public nx4(rx4 rx4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = rx4Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        rx4 rx4Var = this.b;
        switch (b) {
            case 0:
                rx4Var.c(runnable);
                return;
            default:
                rx4Var.c(runnable);
                return;
        }
    }
}

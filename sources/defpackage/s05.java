package defpackage;

import android.view.View;
public final class s05 implements View.OnClickListener {
    public final byte a;
    public final w05 b;
    public final Runnable c;

    public s05(w05 w05Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = w05Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        w05 w05Var = this.b;
        switch (b) {
            case 0:
                w05Var.c(runnable);
                return;
            default:
                w05Var.c(runnable);
                return;
        }
    }
}

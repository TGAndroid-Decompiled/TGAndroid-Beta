package defpackage;

import android.view.View;
public final class n15 implements View.OnClickListener {
    public final byte a;
    public final r15 b;
    public final Runnable c;

    public n15(r15 r15Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = r15Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        r15 r15Var = this.b;
        switch (b) {
            case 0:
                r15Var.c(runnable);
                return;
            default:
                r15Var.c(runnable);
                return;
        }
    }
}

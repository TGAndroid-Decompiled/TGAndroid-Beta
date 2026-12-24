package defpackage;

import android.view.View;
public final class q implements View.OnClickListener {
    public final byte a;
    public final g16 b;
    public final boolean c;
    public final Runnable d;

    public q(g16 g16Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = g16Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        g16 g16Var = this.b;
        switch (b) {
            case 0:
                g16Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                g16Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}

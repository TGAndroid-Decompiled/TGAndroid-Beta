package defpackage;

import android.view.View;
public final class q implements View.OnClickListener {
    public final byte a;
    public final dy5 b;
    public final boolean c;
    public final Runnable d;

    public q(dy5 dy5Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = dy5Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        dy5 dy5Var = this.b;
        switch (b) {
            case 0:
                dy5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                dy5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}

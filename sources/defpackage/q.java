package defpackage;

import android.view.View;
public final class q implements View.OnClickListener {
    public final byte a;
    public final s06 b;
    public final boolean c;
    public final Runnable d;

    public q(s06 s06Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = s06Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        s06 s06Var = this.b;
        switch (b) {
            case 0:
                s06Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                s06Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class q implements View.OnClickListener {
    public final byte a;
    public final by5 b;
    public final boolean c;
    public final Runnable d;

    public q(by5 by5Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = by5Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        by5 by5Var = this.b;
        switch (b) {
            case 0:
                by5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                by5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}

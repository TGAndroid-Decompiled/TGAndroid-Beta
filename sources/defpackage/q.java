package defpackage;

import android.view.View;
public final class q implements View.OnClickListener {
    public final byte a;
    public final t06 b;
    public final boolean c;
    public final Runnable d;

    public q(t06 t06Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = t06Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                t06Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                t06Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}

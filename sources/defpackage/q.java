package defpackage;

import android.view.View;
public final class q implements View.OnClickListener {
    public final byte a;
    public final q06 b;
    public final boolean c;
    public final Runnable d;

    public q(q06 q06Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = q06Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        q06 q06Var = this.b;
        switch (b) {
            case 0:
                q06Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                q06Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}

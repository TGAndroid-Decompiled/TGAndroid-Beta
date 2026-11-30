package defpackage;

import android.view.View;
public final class q implements View.OnClickListener {
    public final byte a;
    public final gv5 b;
    public final boolean c;
    public final Runnable d;

    public q(gv5 gv5Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = gv5Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        gv5 gv5Var = this.b;
        switch (b) {
            case 0:
                gv5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                gv5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}

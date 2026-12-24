package defpackage;

import android.view.View;
public final class p implements View.OnClickListener {
    public final byte a;
    public final g76 b;
    public final boolean c;
    public final Runnable d;

    public p(g76 g76Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = g76Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                g76Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                g76Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}

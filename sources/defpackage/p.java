package defpackage;

import android.view.View;
public final class p implements View.OnClickListener {
    public final byte a;
    public final d76 b;
    public final boolean c;
    public final Runnable d;

    public p(d76 d76Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = d76Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        d76 d76Var = this.b;
        switch (b) {
            case 0:
                d76Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                d76Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}

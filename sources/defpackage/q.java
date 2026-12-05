package defpackage;

import android.view.View;
public final class q implements View.OnClickListener {
    public final byte a;
    public final ny5 b;
    public final boolean c;
    public final Runnable d;

    public q(ny5 ny5Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = ny5Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        ny5 ny5Var = this.b;
        switch (b) {
            case 0:
                ny5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                ny5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class q implements View.OnClickListener {
    public final byte a;
    public final bw5 b;
    public final boolean c;
    public final Runnable d;

    public q(bw5 bw5Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = bw5Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        bw5 bw5Var = this.b;
        switch (b) {
            case 0:
                bw5Var.u();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                bw5Var.u();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}

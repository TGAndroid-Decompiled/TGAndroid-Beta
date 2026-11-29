package defpackage;

import android.view.View;
public final class rv5 implements View.OnClickListener {
    public final byte a;
    public final bw5 b;
    public final Runnable c;

    public rv5(bw5 bw5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = bw5Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        bw5 bw5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (bw5Var.J) {
                    bw5Var.u();
                    return;
                }
                return;
            case 1:
                bw5Var.u();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -bw5Var.K;
                    bw5Var.K = i;
                    hm.A3(i, view, null);
                    xx0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (bw5Var.J) {
                    bw5Var.u();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (bw5Var.J) {
                    bw5Var.u();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (bw5Var.J) {
                    bw5Var.u();
                    return;
                }
                return;
        }
    }
}

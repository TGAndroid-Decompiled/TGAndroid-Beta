package defpackage;

import android.view.View;
public final class tx5 implements View.OnClickListener {
    public final byte a;
    public final dy5 b;
    public final Runnable c;

    public tx5(dy5 dy5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = dy5Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        dy5 dy5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (dy5Var.O) {
                    dy5Var.v();
                    return;
                }
                return;
            case 1:
                dy5Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -dy5Var.P;
                    dy5Var.P = i;
                    pl.C3(i, view, null);
                    wx0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (dy5Var.O) {
                    dy5Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (dy5Var.O) {
                    dy5Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (dy5Var.O) {
                    dy5Var.v();
                    return;
                }
                return;
        }
    }
}

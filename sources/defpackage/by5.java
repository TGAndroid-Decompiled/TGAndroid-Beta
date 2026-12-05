package defpackage;

import android.view.View;
public final class by5 implements View.OnClickListener {
    public final byte a;
    public final ny5 b;
    public final Runnable c;

    public by5(ny5 ny5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ny5Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ny5 ny5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (ny5Var.P) {
                    ny5Var.v();
                    return;
                }
                return;
            case 1:
                ny5Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -ny5Var.Q;
                    ny5Var.Q = i;
                    pl.C3(i, view, null);
                    wx0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (ny5Var.P) {
                    ny5Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (ny5Var.P) {
                    ny5Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (ny5Var.P) {
                    ny5Var.v();
                    return;
                }
                return;
        }
    }
}

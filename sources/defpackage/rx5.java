package defpackage;

import android.view.View;
public final class rx5 implements View.OnClickListener {
    public final byte a;
    public final by5 b;
    public final Runnable c;

    public rx5(by5 by5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = by5Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        by5 by5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (by5Var.O) {
                    by5Var.v();
                    return;
                }
                return;
            case 1:
                by5Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -by5Var.P;
                    by5Var.P = i;
                    ol.B3(i, view, null);
                    vx0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (by5Var.O) {
                    by5Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (by5Var.O) {
                    by5Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (by5Var.O) {
                    by5Var.v();
                    return;
                }
                return;
        }
    }
}

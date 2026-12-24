package defpackage;

import android.view.View;
public final class v66 implements View.OnClickListener {
    public final byte a;
    public final g76 b;
    public final Runnable c;

    public v66(g76 g76Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = g76Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (g76Var.Q) {
                    g76Var.v();
                    return;
                }
                return;
            case 1:
                g76Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -g76Var.R;
                    g76Var.R = i;
                    cn.E3(i, view, null);
                    tz0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (g76Var.Q) {
                    g76Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (g76Var.Q) {
                    g76Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (g76Var.Q) {
                    g76Var.v();
                    return;
                }
                return;
        }
    }
}

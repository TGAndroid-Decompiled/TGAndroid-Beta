package defpackage;

import android.view.View;
public final class v06 implements View.OnClickListener {
    public final byte a;
    public final g16 b;
    public final Runnable c;

    public v06(g16 g16Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = g16Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        g16 g16Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (g16Var.Q) {
                    g16Var.v();
                    return;
                }
                return;
            case 1:
                g16Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -g16Var.R;
                    g16Var.R = i;
                    nm.F3(i, view, null);
                    oy0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                if (runnable != null) {
                    runnable.run();
                }
                if (g16Var.Q) {
                    g16Var.v();
                    return;
                }
                return;
            case 4:
                runnable.run();
                if (g16Var.Q) {
                    g16Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (g16Var.Q) {
                    g16Var.v();
                    return;
                }
                return;
        }
    }
}

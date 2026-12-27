package defpackage;

import android.view.View;
public final class n66 implements View.OnClickListener {
    public final byte a;
    public final y66 b;
    public final Runnable c;

    public n66(y66 y66Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = y66Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        y66 y66Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (y66Var.Q) {
                    y66Var.v();
                    return;
                }
                return;
            case 1:
                y66Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -y66Var.R;
                    y66Var.R = i;
                    an.F3(i, view, null);
                    oz0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                if (runnable != null) {
                    runnable.run();
                }
                if (y66Var.Q) {
                    y66Var.v();
                    return;
                }
                return;
            case 4:
                runnable.run();
                if (y66Var.Q) {
                    y66Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (y66Var.Q) {
                    y66Var.v();
                    return;
                }
                return;
        }
    }
}

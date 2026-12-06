package defpackage;

import android.view.View;
public final class gy5 implements View.OnClickListener {
    public final byte a;
    public final sy5 b;
    public final Runnable c;

    public gy5(sy5 sy5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = sy5Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        sy5 sy5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (sy5Var.Q) {
                    sy5Var.v();
                    return;
                }
                return;
            case 1:
                sy5Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -sy5Var.R;
                    sy5Var.R = i;
                    ul.C3(i, view, null);
                    by0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (sy5Var.Q) {
                    sy5Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (sy5Var.Q) {
                    sy5Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (sy5Var.Q) {
                    sy5Var.v();
                    return;
                }
                return;
        }
    }
}

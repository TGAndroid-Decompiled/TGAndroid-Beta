package defpackage;

import android.view.View;
public final class n56 implements View.OnClickListener {
    public final byte a;
    public final y56 b;
    public final Runnable c;

    public n56(y56 y56Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = y56Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (y56Var.Q) {
                    y56Var.v();
                    return;
                }
                return;
            case 1:
                y56Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -y56Var.R;
                    y56Var.R = i;
                    cm.D3(i, view, null);
                    uy0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (y56Var.Q) {
                    y56Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (y56Var.Q) {
                    y56Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (y56Var.Q) {
                    y56Var.v();
                    return;
                }
                return;
        }
    }
}

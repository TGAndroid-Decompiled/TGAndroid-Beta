package defpackage;

import android.view.View;
public final class s66 implements View.OnClickListener {
    public final byte a;
    public final d76 b;
    public final Runnable c;

    public s66(d76 d76Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = d76Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        d76 d76Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (d76Var.Q) {
                    d76Var.v();
                    return;
                }
                return;
            case 1:
                d76Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -d76Var.R;
                    d76Var.R = i;
                    cn.E3(i, view, null);
                    sz0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                if (runnable != null) {
                    runnable.run();
                }
                if (d76Var.Q) {
                    d76Var.v();
                    return;
                }
                return;
            case 4:
                runnable.run();
                if (d76Var.Q) {
                    d76Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (d76Var.Q) {
                    d76Var.v();
                    return;
                }
                return;
        }
    }
}

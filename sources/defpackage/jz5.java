package defpackage;

import android.view.View;
public final class jz5 implements View.OnClickListener {
    public final byte a;
    public final uz5 b;
    public final Runnable c;

    public jz5(uz5 uz5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = uz5Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        uz5 uz5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (uz5Var.Q) {
                    uz5Var.v();
                    return;
                }
                return;
            case 1:
                uz5Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -uz5Var.R;
                    uz5Var.R = i;
                    am.D3(i, view, null);
                    gy0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (uz5Var.Q) {
                    uz5Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (uz5Var.Q) {
                    uz5Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (uz5Var.Q) {
                    uz5Var.v();
                    return;
                }
                return;
        }
    }
}

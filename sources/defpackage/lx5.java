package defpackage;

import android.view.View;
public final class lx5 implements View.OnClickListener {
    public final byte a;
    public final wx5 b;
    public final Runnable c;

    public lx5(wx5 wx5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = wx5Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        wx5 wx5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (wx5Var.Q) {
                    wx5Var.v();
                    return;
                }
                return;
            case 1:
                wx5Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -wx5Var.R;
                    wx5Var.R = i;
                    pm.F3(i, view, null);
                    dy0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                if (runnable != null) {
                    runnable.run();
                }
                if (wx5Var.Q) {
                    wx5Var.v();
                    return;
                }
                return;
            case 4:
                runnable.run();
                if (wx5Var.Q) {
                    wx5Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (wx5Var.Q) {
                    wx5Var.v();
                    return;
                }
                return;
        }
    }
}

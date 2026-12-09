package defpackage;

import android.view.View;
public final class lz5 implements View.OnClickListener {
    public final byte a;
    public final wz5 b;
    public final Runnable c;

    public lz5(wz5 wz5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = wz5Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (wz5Var.Q) {
                    wz5Var.v();
                    return;
                }
                return;
            case 1:
                wz5Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -wz5Var.R;
                    wz5Var.R = i;
                    bm.D3(i, view, null);
                    gy0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (wz5Var.Q) {
                    wz5Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (wz5Var.Q) {
                    wz5Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (wz5Var.Q) {
                    wz5Var.v();
                    return;
                }
                return;
        }
    }
}

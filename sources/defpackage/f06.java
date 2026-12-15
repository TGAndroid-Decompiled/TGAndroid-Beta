package defpackage;

import android.view.View;
public final class f06 implements View.OnClickListener {
    public final byte a;
    public final q06 b;
    public final Runnable c;

    public f06(q06 q06Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = q06Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        q06 q06Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (q06Var.Q) {
                    q06Var.v();
                    return;
                }
                return;
            case 1:
                q06Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -q06Var.R;
                    q06Var.R = i;
                    bm.D3(i, view, null);
                    gy0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (q06Var.Q) {
                    q06Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (q06Var.Q) {
                    q06Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (q06Var.Q) {
                    q06Var.v();
                    return;
                }
                return;
        }
    }
}

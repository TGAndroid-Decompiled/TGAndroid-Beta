package defpackage;

import android.view.View;
public final class i06 implements View.OnClickListener {
    public final byte a;
    public final t06 b;
    public final Runnable c;

    public i06(t06 t06Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = t06Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (t06Var.Q) {
                    t06Var.v();
                    return;
                }
                return;
            case 1:
                t06Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -t06Var.R;
                    t06Var.R = i;
                    bm.D3(i, view, null);
                    gy0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (t06Var.Q) {
                    t06Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (t06Var.Q) {
                    t06Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (t06Var.Q) {
                    t06Var.v();
                    return;
                }
                return;
        }
    }
}

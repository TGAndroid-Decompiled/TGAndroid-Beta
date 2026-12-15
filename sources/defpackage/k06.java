package defpackage;

import android.view.View;
public final class k06 implements View.OnClickListener {
    public final byte a;
    public final v06 b;
    public final Runnable c;

    public k06(v06 v06Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = v06Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        v06 v06Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (v06Var.Q) {
                    v06Var.v();
                    return;
                }
                return;
            case 1:
                v06Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -v06Var.R;
                    v06Var.R = i;
                    bm.D3(i, view, null);
                    gy0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (v06Var.Q) {
                    v06Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (v06Var.Q) {
                    v06Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (v06Var.Q) {
                    v06Var.v();
                    return;
                }
                return;
        }
    }
}

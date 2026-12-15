package defpackage;

import android.view.View;
public final class h06 implements View.OnClickListener {
    public final byte a;
    public final s06 b;
    public final Runnable c;

    public h06(s06 s06Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = s06Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        s06 s06Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (s06Var.Q) {
                    s06Var.v();
                    return;
                }
                return;
            case 1:
                s06Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -s06Var.R;
                    s06Var.R = i;
                    bm.D3(i, view, null);
                    gy0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (s06Var.Q) {
                    s06Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (s06Var.Q) {
                    s06Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (s06Var.Q) {
                    s06Var.v();
                    return;
                }
                return;
        }
    }
}

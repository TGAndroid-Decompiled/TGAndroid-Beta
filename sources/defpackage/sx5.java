package defpackage;

import android.view.View;
public final class sx5 implements View.OnClickListener {
    public final byte a;
    public final cy5 b;
    public final Runnable c;

    public sx5(cy5 cy5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = cy5Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        cy5 cy5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (cy5Var.O) {
                    cy5Var.v();
                    return;
                }
                return;
            case 1:
                cy5Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -cy5Var.P;
                    cy5Var.P = i;
                    ol.B3(i, view, null);
                    vx0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (cy5Var.O) {
                    cy5Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (cy5Var.O) {
                    cy5Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (cy5Var.O) {
                    cy5Var.v();
                    return;
                }
                return;
        }
    }
}

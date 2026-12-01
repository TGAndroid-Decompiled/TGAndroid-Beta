package defpackage;

import android.view.View;
public final class lm9 implements Runnable {
    public final byte a;
    public final hn9 b;
    public final xk0 c;

    public lm9(hn9 hn9Var, xk0 xk0Var, byte b) {
        this.a = b;
        this.b = hn9Var;
        this.c = xk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xk0 xk0Var = this.c;
        hn9 hn9Var = this.b;
        switch (b) {
            case 0:
                View I1 = hn9Var.I1(xk0Var);
                if (I1 instanceof dr9) {
                    dr9 dr9Var = (dr9) I1;
                    dr9Var.A();
                    dr9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                hn9Var.f3(xk0Var);
                return;
            case 2:
                hn9Var.f3(xk0Var);
                return;
            case 3:
                hn9Var.g3(xk0Var);
                return;
            case 4:
                hn9Var.f3(xk0Var);
                return;
            default:
                hn9Var.f3(xk0Var);
                return;
        }
    }
}

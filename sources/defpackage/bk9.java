package defpackage;

import android.view.View;
public final class bk9 implements Runnable {
    public final byte a;
    public final xk9 b;
    public final mk0 c;

    public bk9(xk9 xk9Var, mk0 mk0Var, byte b) {
        this.a = b;
        this.b = xk9Var;
        this.c = mk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mk0 mk0Var = this.c;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                View F1 = xk9Var.F1(mk0Var);
                if (F1 instanceof so9) {
                    so9 so9Var = (so9) F1;
                    so9Var.A();
                    so9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                xk9Var.c3(mk0Var);
                return;
            case 2:
                xk9Var.c3(mk0Var);
                return;
            case 3:
                xk9Var.d3(mk0Var);
                return;
            case 4:
                xk9Var.c3(mk0Var);
                return;
            default:
                xk9Var.c3(mk0Var);
                return;
        }
    }
}

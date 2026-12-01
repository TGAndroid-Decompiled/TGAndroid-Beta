package defpackage;

import android.view.View;
public final class mm9 implements Runnable {
    public final byte a;
    public final in9 b;
    public final xk0 c;

    public mm9(in9 in9Var, xk0 xk0Var, byte b) {
        this.a = b;
        this.b = in9Var;
        this.c = xk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xk0 xk0Var = this.c;
        in9 in9Var = this.b;
        switch (b) {
            case 0:
                View I1 = in9Var.I1(xk0Var);
                if (I1 instanceof er9) {
                    er9 er9Var = (er9) I1;
                    er9Var.A();
                    er9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                in9Var.f3(xk0Var);
                return;
            case 2:
                in9Var.f3(xk0Var);
                return;
            case 3:
                in9Var.g3(xk0Var);
                return;
            case 4:
                in9Var.f3(xk0Var);
                return;
            default:
                in9Var.f3(xk0Var);
                return;
        }
    }
}

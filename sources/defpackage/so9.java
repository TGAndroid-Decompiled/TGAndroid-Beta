package defpackage;

import android.view.View;
public final class so9 implements Runnable {
    public final byte a;
    public final op9 b;
    public final ql0 c;

    public so9(op9 op9Var, ql0 ql0Var, byte b) {
        this.a = b;
        this.b = op9Var;
        this.c = ql0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ql0 ql0Var = this.c;
        op9 op9Var = this.b;
        switch (b) {
            case 0:
                View J1 = op9Var.J1(ql0Var);
                if (J1 instanceof kt9) {
                    kt9 kt9Var = (kt9) J1;
                    kt9Var.A();
                    kt9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                op9Var.g3(ql0Var);
                return;
            case 2:
                op9Var.g3(ql0Var);
                return;
            case 3:
                op9Var.h3(ql0Var);
                return;
            case 4:
                op9Var.g3(ql0Var);
                return;
            default:
                op9Var.g3(ql0Var);
                return;
        }
    }
}

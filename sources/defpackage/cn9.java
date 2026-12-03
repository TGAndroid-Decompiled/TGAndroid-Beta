package defpackage;

import android.view.View;
public final class cn9 implements Runnable {
    public final byte a;
    public final xn9 b;
    public final kl0 c;

    public cn9(xn9 xn9Var, kl0 kl0Var, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = kl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kl0 kl0Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                View J1 = xn9Var.J1(kl0Var);
                if (J1 instanceof ur9) {
                    ur9 ur9Var = (ur9) J1;
                    ur9Var.A();
                    ur9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                xn9Var.g3(kl0Var);
                return;
            case 2:
                xn9Var.g3(kl0Var);
                return;
            case 3:
                xn9Var.h3(kl0Var);
                return;
            case 4:
                xn9Var.g3(kl0Var);
                return;
            default:
                xn9Var.g3(kl0Var);
                return;
        }
    }
}

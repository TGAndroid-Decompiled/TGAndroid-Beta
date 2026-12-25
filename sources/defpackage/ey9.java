package defpackage;

import android.view.View;
public final class ey9 implements Runnable {
    public final byte a;
    public final az9 b;
    public final mn0 c;

    public ey9(az9 az9Var, mn0 mn0Var, byte b) {
        this.a = b;
        this.b = az9Var;
        this.c = mn0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mn0 mn0Var = this.c;
        az9 az9Var = this.b;
        switch (b) {
            case 0:
                View L1 = az9Var.L1(mn0Var);
                if (L1 instanceof v2a) {
                    v2a v2aVar = (v2a) L1;
                    v2aVar.A();
                    v2aVar.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                az9Var.i3(mn0Var);
                return;
            case 2:
                az9Var.i3(mn0Var);
                return;
            case 3:
                az9Var.j3(mn0Var);
                return;
            case 4:
                az9Var.i3(mn0Var);
                return;
            default:
                az9Var.i3(mn0Var);
                return;
        }
    }
}

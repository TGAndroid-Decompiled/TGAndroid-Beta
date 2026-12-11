package defpackage;

import android.view.View;
public final class fp9 implements Runnable {
    public final byte a;
    public final cq9 b;
    public final wl0 c;

    public fp9(cq9 cq9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = cq9Var;
        this.c = wl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        cq9 cq9Var = this.b;
        switch (b) {
            case 0:
                View J1 = cq9Var.J1(wl0Var);
                if (J1 instanceof xt9) {
                    xt9 xt9Var = (xt9) J1;
                    xt9Var.A();
                    xt9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                cq9Var.g3(wl0Var);
                return;
            case 2:
                cq9Var.g3(wl0Var);
                return;
            case 3:
                cq9Var.h3(wl0Var);
                return;
            case 4:
                cq9Var.g3(wl0Var);
                return;
            default:
                cq9Var.g3(wl0Var);
                return;
        }
    }
}

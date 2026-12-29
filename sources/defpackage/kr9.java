package defpackage;

import android.view.View;
public final class kr9 implements Runnable {
    public final byte a;
    public final fs9 b;
    public final nm0 c;

    public kr9(fs9 fs9Var, nm0 nm0Var, byte b) {
        this.a = b;
        this.b = fs9Var;
        this.c = nm0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nm0 nm0Var = this.c;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                View L1 = fs9Var.L1(nm0Var);
                if (L1 instanceof bw9) {
                    bw9 bw9Var = (bw9) L1;
                    bw9Var.A();
                    bw9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                fs9Var.i3(nm0Var);
                return;
            case 2:
                fs9Var.i3(nm0Var);
                return;
            case 3:
                fs9Var.j3(nm0Var);
                return;
            case 4:
                fs9Var.i3(nm0Var);
                return;
            default:
                fs9Var.i3(nm0Var);
                return;
        }
    }
}

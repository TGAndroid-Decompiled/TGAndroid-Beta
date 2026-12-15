package defpackage;

import android.view.View;
public final class oq9 implements Runnable {
    public final byte a;
    public final jr9 b;
    public final wl0 c;

    public oq9(jr9 jr9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = jr9Var;
        this.c = wl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                View J1 = jr9Var.J1(wl0Var);
                if (J1 instanceof fv9) {
                    fv9 fv9Var = (fv9) J1;
                    fv9Var.A();
                    fv9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                jr9Var.g3(wl0Var);
                return;
            case 2:
                jr9Var.g3(wl0Var);
                return;
            case 3:
                jr9Var.h3(wl0Var);
                return;
            case 4:
                jr9Var.g3(wl0Var);
                return;
            default:
                jr9Var.g3(wl0Var);
                return;
        }
    }
}

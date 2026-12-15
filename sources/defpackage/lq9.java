package defpackage;

import android.view.View;
public final class lq9 implements Runnable {
    public final byte a;
    public final gr9 b;
    public final wl0 c;

    public lq9(gr9 gr9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = gr9Var;
        this.c = wl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                View J1 = gr9Var.J1(wl0Var);
                if (J1 instanceof cv9) {
                    cv9 cv9Var = (cv9) J1;
                    cv9Var.A();
                    cv9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                gr9Var.g3(wl0Var);
                return;
            case 2:
                gr9Var.g3(wl0Var);
                return;
            case 3:
                gr9Var.h3(wl0Var);
                return;
            case 4:
                gr9Var.g3(wl0Var);
                return;
            default:
                gr9Var.g3(wl0Var);
                return;
        }
    }
}

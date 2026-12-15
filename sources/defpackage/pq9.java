package defpackage;

import android.view.View;
public final class pq9 implements Runnable {
    public final byte a;
    public final kr9 b;
    public final wl0 c;

    public pq9(kr9 kr9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = kr9Var;
        this.c = wl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                View J1 = kr9Var.J1(wl0Var);
                if (J1 instanceof gv9) {
                    gv9 gv9Var = (gv9) J1;
                    gv9Var.A();
                    gv9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                kr9Var.g3(wl0Var);
                return;
            case 2:
                kr9Var.g3(wl0Var);
                return;
            case 3:
                kr9Var.h3(wl0Var);
                return;
            case 4:
                kr9Var.g3(wl0Var);
                return;
            default:
                kr9Var.g3(wl0Var);
                return;
        }
    }
}

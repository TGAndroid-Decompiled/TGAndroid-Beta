package defpackage;

import android.view.View;
public final class rq9 implements Runnable {
    public final byte a;
    public final mr9 b;
    public final wl0 c;

    public rq9(mr9 mr9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = mr9Var;
        this.c = wl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        mr9 mr9Var = this.b;
        switch (b) {
            case 0:
                View J1 = mr9Var.J1(wl0Var);
                if (J1 instanceof jv9) {
                    jv9 jv9Var = (jv9) J1;
                    jv9Var.A();
                    jv9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                mr9Var.g3(wl0Var);
                return;
            case 2:
                mr9Var.g3(wl0Var);
                return;
            case 3:
                mr9Var.h3(wl0Var);
                return;
            case 4:
                mr9Var.g3(wl0Var);
                return;
            default:
                mr9Var.g3(wl0Var);
                return;
        }
    }
}

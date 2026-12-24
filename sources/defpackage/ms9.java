package defpackage;

import android.view.View;
public final class ms9 implements Runnable {
    public final byte a;
    public final ht9 b;
    public final vl0 c;

    public ms9(ht9 ht9Var, vl0 vl0Var, byte b) {
        this.a = b;
        this.b = ht9Var;
        this.c = vl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vl0 vl0Var = this.c;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                View K1 = ht9Var.K1(vl0Var);
                if (K1 instanceof dx9) {
                    dx9 dx9Var = (dx9) K1;
                    dx9Var.A();
                    dx9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                ht9Var.h3(vl0Var);
                return;
            case 2:
                ht9Var.h3(vl0Var);
                return;
            case 3:
                ht9Var.i3(vl0Var);
                return;
            case 4:
                ht9Var.h3(vl0Var);
                return;
            default:
                ht9Var.h3(vl0Var);
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class ox9 implements Runnable {
    public final byte a;
    public final ky9 b;
    public final mm0 c;

    public ox9(ky9 ky9Var, mm0 mm0Var, byte b) {
        this.a = b;
        this.b = ky9Var;
        this.c = mm0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mm0 mm0Var = this.c;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                View J1 = ky9Var.J1(mm0Var);
                if (J1 instanceof g2a) {
                    g2a g2aVar = (g2a) J1;
                    g2aVar.A();
                    g2aVar.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                ky9Var.g3(mm0Var);
                return;
            case 2:
                ky9Var.g3(mm0Var);
                return;
            case 3:
                ky9Var.h3(mm0Var);
                return;
            case 4:
                ky9Var.g3(mm0Var);
                return;
            default:
                ky9Var.g3(mm0Var);
                return;
        }
    }
}

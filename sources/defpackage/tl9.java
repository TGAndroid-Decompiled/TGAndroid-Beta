package defpackage;

import android.view.View;
public final class tl9 implements Runnable {
    public final byte a;
    public final om9 b;
    public final hm0 c;

    public tl9(om9 om9Var, hm0 hm0Var, byte b) {
        this.a = b;
        this.b = om9Var;
        this.c = hm0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hm0 hm0Var = this.c;
        om9 om9Var = this.b;
        switch (b) {
            case 0:
                View L1 = om9Var.L1(hm0Var);
                if (L1 instanceof cq9) {
                    cq9 cq9Var = (cq9) L1;
                    cq9Var.A();
                    cq9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                om9Var.i3(hm0Var);
                return;
            case 2:
                om9Var.i3(hm0Var);
                return;
            case 3:
                om9Var.j3(hm0Var);
                return;
            case 4:
                om9Var.i3(hm0Var);
                return;
            default:
                om9Var.i3(hm0Var);
                return;
        }
    }
}

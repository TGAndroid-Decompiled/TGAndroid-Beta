package defpackage;

import android.view.View;
public final class lk9 implements Runnable {
    public final byte a;
    public final hl9 b;
    public final ml0 c;

    public lk9(hl9 hl9Var, ml0 ml0Var, byte b) {
        this.a = b;
        this.b = hl9Var;
        this.c = ml0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ml0 ml0Var = this.c;
        hl9 hl9Var = this.b;
        switch (b) {
            case 0:
                View E1 = hl9Var.E1(ml0Var);
                if (E1 instanceof cp9) {
                    cp9 cp9Var = (cp9) E1;
                    cp9Var.A();
                    cp9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                hl9Var.b3(ml0Var);
                return;
            case 2:
                hl9Var.b3(ml0Var);
                return;
            case 3:
                hl9Var.c3(ml0Var);
                return;
            case 4:
                hl9Var.b3(ml0Var);
                return;
            default:
                hl9Var.b3(ml0Var);
                return;
        }
    }
}

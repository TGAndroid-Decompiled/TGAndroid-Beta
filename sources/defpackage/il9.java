package defpackage;

import android.view.View;
public final class il9 implements Runnable {
    public final byte a;
    public final em9 b;
    public final mk0 c;

    public il9(em9 em9Var, mk0 mk0Var, byte b) {
        this.a = b;
        this.b = em9Var;
        this.c = mk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mk0 mk0Var = this.c;
        em9 em9Var = this.b;
        switch (b) {
            case 0:
                View F1 = em9Var.F1(mk0Var);
                if (F1 instanceof aq9) {
                    aq9 aq9Var = (aq9) F1;
                    aq9Var.A();
                    aq9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                em9Var.c3(mk0Var);
                return;
            case 2:
                em9Var.c3(mk0Var);
                return;
            case 3:
                em9Var.d3(mk0Var);
                return;
            case 4:
                em9Var.c3(mk0Var);
                return;
            default:
                em9Var.c3(mk0Var);
                return;
        }
    }
}

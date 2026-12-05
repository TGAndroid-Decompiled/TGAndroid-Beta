package defpackage;

import android.view.View;
public final class co4 implements Runnable {
    public final byte a;
    public final eo4 b;

    public co4(eo4 eo4Var, byte b) {
        this.a = b;
        this.b = eo4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eo4 eo4Var = this.b;
        switch (b) {
            case 0:
                View view = eo4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    do4 do4Var = eo4Var.s;
                    do4Var.getClass();
                    System.currentTimeMillis();
                    do4Var.c = false;
                    eo4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = eo4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    do4 do4Var2 = eo4Var.s;
                    do4Var2.b = false;
                    do4Var2.a();
                    return;
                }
                return;
        }
    }
}

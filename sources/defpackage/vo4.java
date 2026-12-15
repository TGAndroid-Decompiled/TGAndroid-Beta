package defpackage;

import android.view.View;
public final class vo4 implements Runnable {
    public final byte a;
    public final xo4 b;

    public vo4(xo4 xo4Var, byte b) {
        this.a = b;
        this.b = xo4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xo4 xo4Var = this.b;
        switch (b) {
            case 0:
                View view = xo4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    wo4 wo4Var = xo4Var.s;
                    wo4Var.getClass();
                    System.currentTimeMillis();
                    wo4Var.c = false;
                    xo4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = xo4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    wo4 wo4Var2 = xo4Var.s;
                    wo4Var2.b = false;
                    wo4Var2.a();
                    return;
                }
                return;
        }
    }
}

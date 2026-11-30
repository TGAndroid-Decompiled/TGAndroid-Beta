package defpackage;

import android.view.View;
public final class bm4 implements Runnable {
    public final byte a;
    public final dm4 b;

    public bm4(dm4 dm4Var, byte b) {
        this.a = b;
        this.b = dm4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dm4 dm4Var = this.b;
        switch (b) {
            case 0:
                View view = dm4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    cm4 cm4Var = dm4Var.s;
                    cm4Var.getClass();
                    System.currentTimeMillis();
                    cm4Var.c = false;
                    dm4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = dm4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    cm4 cm4Var2 = dm4Var.s;
                    cm4Var2.b = false;
                    cm4Var2.a();
                    return;
                }
                return;
        }
    }
}

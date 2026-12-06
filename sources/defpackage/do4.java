package defpackage;

import android.view.View;
public final class do4 implements Runnable {
    public final byte a;
    public final fo4 b;

    public do4(fo4 fo4Var, byte b) {
        this.a = b;
        this.b = fo4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fo4 fo4Var = this.b;
        switch (b) {
            case 0:
                View view = fo4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    eo4 eo4Var = fo4Var.s;
                    eo4Var.getClass();
                    System.currentTimeMillis();
                    eo4Var.c = false;
                    fo4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = fo4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    eo4 eo4Var2 = fo4Var.s;
                    eo4Var2.b = false;
                    eo4Var2.a();
                    return;
                }
                return;
        }
    }
}

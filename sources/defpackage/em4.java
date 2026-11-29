package defpackage;

import android.view.View;
public final class em4 implements Runnable {
    public final byte a;
    public final gm4 b;

    public em4(gm4 gm4Var, byte b) {
        this.a = b;
        this.b = gm4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gm4 gm4Var = this.b;
        switch (b) {
            case 0:
                View view = gm4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    fm4 fm4Var = gm4Var.s;
                    fm4Var.getClass();
                    System.currentTimeMillis();
                    fm4Var.c = false;
                    gm4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = gm4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    fm4 fm4Var2 = gm4Var.s;
                    fm4Var2.b = false;
                    fm4Var2.a();
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class ho4 implements Runnable {
    public final byte a;
    public final jo4 b;

    public ho4(jo4 jo4Var, byte b) {
        this.a = b;
        this.b = jo4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jo4 jo4Var = this.b;
        switch (b) {
            case 0:
                View view = jo4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    io4 io4Var = jo4Var.s;
                    io4Var.getClass();
                    System.currentTimeMillis();
                    io4Var.c = false;
                    jo4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = jo4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    io4 io4Var2 = jo4Var.s;
                    io4Var2.b = false;
                    io4Var2.a();
                    return;
                }
                return;
        }
    }
}

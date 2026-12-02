package defpackage;

import android.view.View;
public final class sn4 implements Runnable {
    public final byte a;
    public final un4 b;

    public sn4(un4 un4Var, byte b) {
        this.a = b;
        this.b = un4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        un4 un4Var = this.b;
        switch (b) {
            case 0:
                View view = un4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    tn4 tn4Var = un4Var.s;
                    tn4Var.getClass();
                    System.currentTimeMillis();
                    tn4Var.c = false;
                    un4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = un4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    tn4 tn4Var2 = un4Var.s;
                    tn4Var2.b = false;
                    tn4Var2.a();
                    return;
                }
                return;
        }
    }
}

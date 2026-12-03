package defpackage;

import android.view.View;
public final class rn4 implements Runnable {
    public final byte a;
    public final tn4 b;

    public rn4(tn4 tn4Var, byte b) {
        this.a = b;
        this.b = tn4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tn4 tn4Var = this.b;
        switch (b) {
            case 0:
                View view = tn4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    sn4 sn4Var = tn4Var.s;
                    sn4Var.getClass();
                    System.currentTimeMillis();
                    sn4Var.c = false;
                    tn4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = tn4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    sn4 sn4Var2 = tn4Var.s;
                    sn4Var2.b = false;
                    sn4Var2.a();
                    return;
                }
                return;
        }
    }
}

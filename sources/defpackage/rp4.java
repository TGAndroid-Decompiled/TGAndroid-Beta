package defpackage;

import android.view.View;
public final class rp4 implements Runnable {
    public final byte a;
    public final tp4 b;

    public rp4(tp4 tp4Var, byte b) {
        this.a = b;
        this.b = tp4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tp4 tp4Var = this.b;
        switch (b) {
            case 0:
                View view = tp4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    sp4 sp4Var = tp4Var.s;
                    sp4Var.getClass();
                    System.currentTimeMillis();
                    sp4Var.c = false;
                    tp4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = tp4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    sp4 sp4Var2 = tp4Var.s;
                    sp4Var2.b = false;
                    sp4Var2.a();
                    return;
                }
                return;
        }
    }
}

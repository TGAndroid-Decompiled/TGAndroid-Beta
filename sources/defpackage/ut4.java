package defpackage;

import android.view.View;
public final class ut4 implements Runnable {
    public final byte a;
    public final wt4 b;

    public ut4(wt4 wt4Var, byte b) {
        this.a = b;
        this.b = wt4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wt4 wt4Var = this.b;
        switch (b) {
            case 0:
                View view = wt4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    vt4 vt4Var = wt4Var.s;
                    vt4Var.getClass();
                    System.currentTimeMillis();
                    vt4Var.c = false;
                    wt4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = wt4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    vt4 vt4Var2 = wt4Var.s;
                    vt4Var2.b = false;
                    vt4Var2.a();
                    return;
                }
                return;
        }
    }
}

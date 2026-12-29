package defpackage;

import android.view.View;
public final class sp4 implements Runnable {
    public final byte a;
    public final up4 b;

    public sp4(up4 up4Var, byte b) {
        this.a = b;
        this.b = up4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        up4 up4Var = this.b;
        switch (b) {
            case 0:
                View view = up4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    tp4 tp4Var = up4Var.s;
                    tp4Var.getClass();
                    System.currentTimeMillis();
                    tp4Var.c = false;
                    up4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = up4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    tp4 tp4Var2 = up4Var.s;
                    tp4Var2.b = false;
                    tp4Var2.a();
                    return;
                }
                return;
        }
    }
}

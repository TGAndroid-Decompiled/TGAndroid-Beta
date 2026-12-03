package defpackage;

import android.view.View;
public final class tn4 implements Runnable {
    public final byte a;
    public final vn4 b;

    public tn4(vn4 vn4Var, byte b) {
        this.a = b;
        this.b = vn4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vn4 vn4Var = this.b;
        switch (b) {
            case 0:
                View view = vn4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    un4 un4Var = vn4Var.s;
                    un4Var.getClass();
                    System.currentTimeMillis();
                    un4Var.c = false;
                    vn4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = vn4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    un4 un4Var2 = vn4Var.s;
                    un4Var2.b = false;
                    un4Var2.a();
                    return;
                }
                return;
        }
    }
}

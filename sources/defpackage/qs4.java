package defpackage;

import android.view.View;
public final class qs4 implements Runnable {
    public final byte a;
    public final ss4 b;

    public qs4(ss4 ss4Var, byte b) {
        this.a = b;
        this.b = ss4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ss4 ss4Var = this.b;
        switch (b) {
            case 0:
                View view = ss4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    rs4 rs4Var = ss4Var.s;
                    rs4Var.getClass();
                    System.currentTimeMillis();
                    rs4Var.c = false;
                    ss4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = ss4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    rs4 rs4Var2 = ss4Var.s;
                    rs4Var2.b = false;
                    rs4Var2.a();
                    return;
                }
                return;
        }
    }
}

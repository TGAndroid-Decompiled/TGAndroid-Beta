package defpackage;

import android.view.View;
public final class gn4 implements Runnable {
    public final byte a;
    public final in4 b;

    public gn4(in4 in4Var, byte b) {
        this.a = b;
        this.b = in4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        in4 in4Var = this.b;
        switch (b) {
            case 0:
                View view = in4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    hn4 hn4Var = in4Var.s;
                    hn4Var.getClass();
                    System.currentTimeMillis();
                    hn4Var.c = false;
                    in4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = in4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    hn4 hn4Var2 = in4Var.s;
                    hn4Var2.b = false;
                    hn4Var2.a();
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class io4 implements Runnable {
    public final byte a;
    public final ko4 b;

    public io4(ko4 ko4Var, byte b) {
        this.a = b;
        this.b = ko4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ko4 ko4Var = this.b;
        switch (b) {
            case 0:
                View view = ko4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    jo4 jo4Var = ko4Var.s;
                    jo4Var.getClass();
                    System.currentTimeMillis();
                    jo4Var.c = false;
                    ko4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = ko4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    jo4 jo4Var2 = ko4Var.s;
                    jo4Var2.b = false;
                    jo4Var2.a();
                    return;
                }
                return;
        }
    }
}

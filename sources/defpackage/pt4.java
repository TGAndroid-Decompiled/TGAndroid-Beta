package defpackage;

import android.view.View;
public final class pt4 implements Runnable {
    public final byte a;
    public final rt4 b;

    public pt4(rt4 rt4Var, byte b) {
        this.a = b;
        this.b = rt4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rt4 rt4Var = this.b;
        switch (b) {
            case 0:
                View view = rt4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    qt4 qt4Var = rt4Var.s;
                    qt4Var.getClass();
                    System.currentTimeMillis();
                    qt4Var.c = false;
                    rt4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = rt4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    qt4 qt4Var2 = rt4Var.s;
                    qt4Var2.b = false;
                    qt4Var2.a();
                    return;
                }
                return;
        }
    }
}

package defpackage;

import org.telegram.ui.Components.UndoView;
public final class au1 implements Runnable {
    public final byte a;
    public final iu1 b;
    public final z77 c;

    public au1(iu1 iu1Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = iu1Var;
        this.c = z77Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        z77 z77Var = this.c;
        iu1 iu1Var = this.b;
        switch (b) {
            case 0:
                wu1 wu1Var = iu1Var.a;
                wu1Var.o6();
                UndoView undoView = wu1Var.R3;
                if (undoView != null) {
                    if (wu1Var.e0.getVisibility() == 0 && wu1Var.X.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, z77Var.F0(), null, null, new au1(iu1Var, z77Var, (byte) 2));
                    return;
                }
                return;
            case 1:
                wu1 wu1Var2 = iu1Var.a;
                wu1Var2.Gc = z77Var.j1();
                wu1Var2.Hc = 0;
                return;
            default:
                wu1 wu1Var3 = iu1Var.a;
                if (wu1Var3.y5()) {
                    fba d = fba.d(z77Var.F0(), wu1Var3.q6, wu1Var3.K5, wu1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                    d.K = wu1Var3.h7();
                    wu1Var3.getSendMessagesHelper().q0(d);
                    return;
                }
                return;
        }
    }
}

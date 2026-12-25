package defpackage;

import org.telegram.ui.Components.UndoView;
public final class pw1 implements Runnable {
    public final byte a;
    public final gx1 b;
    public final qh7 c;

    public pw1(gx1 gx1Var, qh7 qh7Var, byte b) {
        this.a = b;
        this.b = gx1Var;
        this.c = qh7Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        qh7 qh7Var = this.c;
        gx1 gx1Var = this.b;
        switch (b) {
            case 0:
                wx1 wx1Var = gx1Var.a;
                wx1Var.o6();
                UndoView undoView = wx1Var.R3;
                if (undoView != null) {
                    if (wx1Var.e0.getVisibility() == 0 && wx1Var.X.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, qh7Var.F0(), null, null, new pw1(gx1Var, qh7Var, (byte) 2));
                    return;
                }
                return;
            case 1:
                wx1 wx1Var2 = gx1Var.a;
                wx1Var2.Fc = qh7Var.i1();
                wx1Var2.Gc = 0;
                return;
            default:
                wx1 wx1Var3 = gx1Var.a;
                if (wx1Var3.x5()) {
                    cpa b2 = cpa.b(qh7Var.F0(), wx1Var3.p6, wx1Var3.J5, wx1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = wx1Var3.e7();
                    wx1Var3.getSendMessagesHelper().q0(b2);
                    return;
                }
                return;
        }
    }
}

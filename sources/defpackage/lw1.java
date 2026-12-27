package defpackage;

import org.telegram.ui.Components.UndoView;
public final class lw1 implements Runnable {
    public final byte a;
    public final bx1 b;
    public final vh7 c;

    public lw1(bx1 bx1Var, vh7 vh7Var, byte b) {
        this.a = b;
        this.b = bx1Var;
        this.c = vh7Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        vh7 vh7Var = this.c;
        bx1 bx1Var = this.b;
        switch (b) {
            case 0:
                rx1 rx1Var = bx1Var.a;
                rx1Var.Gc = vh7Var.i1();
                rx1Var.Hc = 0;
                return;
            case 1:
                rx1 rx1Var2 = bx1Var.a;
                rx1Var2.o6();
                UndoView undoView = rx1Var2.R3;
                if (undoView != null) {
                    if (rx1Var2.e0.getVisibility() == 0 && rx1Var2.X.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, vh7Var.F0(), null, null, new lw1(bx1Var, vh7Var, (byte) 2));
                    return;
                }
                return;
            default:
                rx1 rx1Var3 = bx1Var.a;
                if (rx1Var3.y5()) {
                    upa b2 = upa.b(vh7Var.F0(), rx1Var3.q6, rx1Var3.K5, rx1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = rx1Var3.h7();
                    rx1Var3.getSendMessagesHelper().q0(b2);
                    return;
                }
                return;
        }
    }
}

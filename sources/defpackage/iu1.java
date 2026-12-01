package defpackage;

import org.telegram.ui.Components.UndoView;
public final class iu1 implements Runnable {
    public final byte a;
    public final yu1 b;
    public final z77 c;

    public iu1(yu1 yu1Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = yu1Var;
        this.c = z77Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        z77 z77Var = this.c;
        yu1 yu1Var = this.b;
        switch (b) {
            case 0:
                ov1 ov1Var = yu1Var.a;
                ov1Var.h6();
                UndoView undoView = ov1Var.N3;
                if (undoView != null) {
                    if (ov1Var.a0.getVisibility() == 0 && ov1Var.T.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, z77Var.C0(), null, null, new iu1(yu1Var, z77Var, (byte) 2));
                    return;
                }
                return;
            case 1:
                ov1 ov1Var2 = yu1Var.a;
                ov1Var2.pc = z77Var.e1();
                ov1Var2.qc = 0;
                return;
            default:
                ov1 ov1Var3 = yu1Var.a;
                if (ov1Var3.q5()) {
                    ica b2 = ica.b(z77Var.C0(), ov1Var3.l6, ov1Var3.F5, ov1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = ov1Var3.W6();
                    ov1Var3.getSendMessagesHelper().q0(b2);
                    return;
                }
                return;
        }
    }
}

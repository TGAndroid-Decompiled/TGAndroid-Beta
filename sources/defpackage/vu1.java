package defpackage;

import org.telegram.ui.Components.UndoView;
public final class vu1 implements Runnable {
    public final byte a;
    public final lv1 b;
    public final t87 c;

    public vu1(lv1 lv1Var, t87 t87Var, byte b) {
        this.a = b;
        this.b = lv1Var;
        this.c = t87Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        t87 t87Var = this.c;
        lv1 lv1Var = this.b;
        switch (b) {
            case 0:
                bw1 bw1Var = lv1Var.a;
                bw1Var.i6();
                UndoView undoView = bw1Var.N3;
                if (undoView != null) {
                    if (bw1Var.a0.getVisibility() == 0 && bw1Var.T.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, t87Var.C0(), null, null, new vu1(lv1Var, t87Var, (byte) 2));
                    return;
                }
                return;
            case 1:
                bw1 bw1Var2 = lv1Var.a;
                bw1Var2.pc = t87Var.e1();
                bw1Var2.qc = 0;
                return;
            default:
                bw1 bw1Var3 = lv1Var.a;
                if (bw1Var3.r5()) {
                    bda b2 = bda.b(t87Var.C0(), bw1Var3.l6, bw1Var3.F5, bw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = bw1Var3.X6();
                    bw1Var3.getSendMessagesHelper().q0(b2);
                    return;
                }
                return;
        }
    }
}

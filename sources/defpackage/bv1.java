package defpackage;

import org.telegram.ui.Components.UndoView;
public final class bv1 implements Runnable {
    public final byte a;
    public final rv1 b;
    public final ca7 c;

    public bv1(rv1 rv1Var, ca7 ca7Var, byte b) {
        this.a = b;
        this.b = rv1Var;
        this.c = ca7Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        ca7 ca7Var = this.c;
        rv1 rv1Var = this.b;
        switch (b) {
            case 0:
                hw1 hw1Var = rv1Var.a;
                hw1Var.j6();
                UndoView undoView = hw1Var.N3;
                if (undoView != null) {
                    if (hw1Var.a0.getVisibility() == 0 && hw1Var.T.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, ca7Var.C0(), null, null, new bv1(rv1Var, ca7Var, (byte) 2));
                    return;
                }
                return;
            case 1:
                hw1 hw1Var2 = rv1Var.a;
                hw1Var2.yc = ca7Var.f1();
                hw1Var2.zc = 0;
                return;
            default:
                hw1 hw1Var3 = rv1Var.a;
                if (hw1Var3.s5()) {
                    gfa b2 = gfa.b(ca7Var.C0(), hw1Var3.l6, hw1Var3.F5, hw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = hw1Var3.Y6();
                    hw1Var3.getSendMessagesHelper().q0(b2);
                    return;
                }
                return;
        }
    }
}

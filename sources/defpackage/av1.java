package defpackage;

import org.telegram.ui.Components.UndoView;
public final class av1 implements Runnable {
    public final byte a;
    public final qv1 b;
    public final k97 c;

    public av1(qv1 qv1Var, k97 k97Var, byte b) {
        this.a = b;
        this.b = qv1Var;
        this.c = k97Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        k97 k97Var = this.c;
        qv1 qv1Var = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = qv1Var.a;
                gw1Var.i6();
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    if (gw1Var.a0.getVisibility() == 0 && gw1Var.T.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, k97Var.C0(), null, null, new av1(qv1Var, k97Var, (byte) 2));
                    return;
                }
                return;
            case 1:
                gw1 gw1Var2 = qv1Var.a;
                gw1Var2.uc = k97Var.f1();
                gw1Var2.vc = 0;
                return;
            default:
                gw1 gw1Var3 = qv1Var.a;
                if (gw1Var3.r5()) {
                    tea b2 = tea.b(k97Var.C0(), gw1Var3.l6, gw1Var3.F5, gw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = gw1Var3.X6();
                    gw1Var3.getSendMessagesHelper().q0(b2);
                    return;
                }
                return;
        }
    }
}

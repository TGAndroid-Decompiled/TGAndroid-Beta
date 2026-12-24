package defpackage;

import org.telegram.ui.Components.UndoView;
public final class tu1 implements Runnable {
    public final byte a;
    public final jv1 b;
    public final fc7 c;

    public tu1(jv1 jv1Var, fc7 fc7Var, byte b) {
        this.a = b;
        this.b = jv1Var;
        this.c = fc7Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        fc7 fc7Var = this.c;
        jv1 jv1Var = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = jv1Var.a;
                zv1Var.h6();
                UndoView undoView = zv1Var.O3;
                if (undoView != null) {
                    if (zv1Var.b0.getVisibility() == 0 && zv1Var.U.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, fc7Var.F0(), null, null, new tu1(jv1Var, fc7Var, (byte) 2));
                    return;
                }
                return;
            case 1:
                zv1 zv1Var2 = jv1Var.a;
                zv1Var2.Ac = fc7Var.i1();
                zv1Var2.Bc = 0;
                return;
            default:
                zv1 zv1Var3 = jv1Var.a;
                if (zv1Var3.q5()) {
                    nia b2 = nia.b(fc7Var.F0(), zv1Var3.m6, zv1Var3.G5, zv1Var3.n4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = zv1Var3.W6();
                    zv1Var3.getSendMessagesHelper().q0(b2);
                    return;
                }
                return;
        }
    }
}

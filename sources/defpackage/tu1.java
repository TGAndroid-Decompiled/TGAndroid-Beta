package defpackage;

import org.telegram.ui.Components.UndoView;
public final class tu1 implements Runnable {
    public final byte a;
    public final jv1 b;
    public final s67 c;

    public tu1(jv1 jv1Var, s67 s67Var, byte b) {
        this.a = b;
        this.b = jv1Var;
        this.c = s67Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        s67 s67Var = this.c;
        jv1 jv1Var = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = jv1Var.a;
                zv1Var.i6();
                UndoView undoView = zv1Var.N3;
                if (undoView != null) {
                    if (zv1Var.a0.getVisibility() == 0 && zv1Var.T.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, s67Var.C0(), null, null, new tu1(jv1Var, s67Var, (byte) 2));
                    return;
                }
                return;
            case 1:
                zv1 zv1Var2 = jv1Var.a;
                zv1Var2.oc = s67Var.e1();
                zv1Var2.pc = 0;
                return;
            default:
                zv1 zv1Var3 = jv1Var.a;
                if (zv1Var3.r5()) {
                    haa b2 = haa.b(s67Var.C0(), zv1Var3.l6, zv1Var3.F5, zv1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = zv1Var3.X6();
                    zv1Var3.getSendMessagesHelper().q0(b2);
                    return;
                }
                return;
        }
    }
}

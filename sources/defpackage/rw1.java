package defpackage;

import org.telegram.ui.Components.UndoView;
public final class rw1 implements Runnable {
    public final byte a;
    public final ix1 b;
    public final fi7 c;

    public rw1(ix1 ix1Var, fi7 fi7Var, byte b) {
        this.a = b;
        this.b = ix1Var;
        this.c = fi7Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        fi7 fi7Var = this.c;
        ix1 ix1Var = this.b;
        switch (b) {
            case 0:
                yx1 yx1Var = ix1Var.a;
                yx1Var.o6();
                UndoView undoView = yx1Var.R3;
                if (undoView != null) {
                    if (yx1Var.e0.getVisibility() == 0 && yx1Var.X.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, fi7Var.F0(), null, null, new rw1(ix1Var, fi7Var, (byte) 2));
                    return;
                }
                return;
            case 1:
                yx1 yx1Var2 = ix1Var.a;
                yx1Var2.Fc = fi7Var.i1();
                yx1Var2.Gc = 0;
                return;
            default:
                yx1 yx1Var3 = ix1Var.a;
                if (yx1Var3.x5()) {
                    cqa b2 = cqa.b(fi7Var.F0(), yx1Var3.p6, yx1Var3.J5, yx1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = yx1Var3.e7();
                    yx1Var3.getSendMessagesHelper().q0(b2);
                    return;
                }
                return;
        }
    }
}

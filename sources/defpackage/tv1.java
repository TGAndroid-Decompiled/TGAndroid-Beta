package defpackage;

import org.telegram.ui.Components.UndoView;
public final class tv1 implements Runnable {
    public final byte a;
    public final jw1 b;
    public final ug7 c;

    public tv1(jw1 jw1Var, ug7 ug7Var, byte b) {
        this.a = b;
        this.b = jw1Var;
        this.c = ug7Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        ug7 ug7Var = this.c;
        jw1 jw1Var = this.b;
        switch (b) {
            case 0:
                zw1 zw1Var = jw1Var.a;
                zw1Var.o6();
                UndoView undoView = zw1Var.Q3;
                if (undoView != null) {
                    if (zw1Var.d0.getVisibility() == 0 && zw1Var.W.getVisibility() != 0) {
                        i = 16;
                    } else {
                        i = 17;
                    }
                    undoView.k(0L, i, ug7Var.C0(), null, null, new tv1(jw1Var, ug7Var, (byte) 2));
                    return;
                }
                return;
            case 1:
                zw1 zw1Var2 = jw1Var.a;
                zw1Var2.Bc = ug7Var.f1();
                zw1Var2.Cc = 0;
                return;
            default:
                zw1 zw1Var3 = jw1Var.a;
                if (zw1Var3.x5()) {
                    loa b2 = loa.b(ug7Var.C0(), zw1Var3.o6, zw1Var3.I5, zw1Var3.p4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = zw1Var3.d7();
                    zw1Var3.getSendMessagesHelper().q0(b2);
                    return;
                }
                return;
        }
    }
}

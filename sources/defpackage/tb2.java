package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class tb2 implements r90 {
    public final o8[] a;
    public final wb2 b;

    public tb2(wb2 wb2Var, o8[] o8VarArr) {
        this.b = wb2Var;
        this.a = o8VarArr;
    }

    @Override
    public final void dismiss() {
        o8 o8Var = this.a[0];
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override
    public final void o(int i, int i2) {
        int i3;
        rx1 rx1Var = this.b.K;
        if (rx1Var != null) {
            rx1Var.getMessagesController().c5(i, rx1Var.a());
            TLRPC.ChatFull chatFull = rx1Var.y8;
            TLRPC.UserFull userFull = rx1Var.z8;
            if (userFull != null || chatFull != null) {
                rx1Var.o6();
                UndoView undoView = rx1Var.R3;
                if (undoView != null) {
                    long a = rx1Var.a();
                    TLRPC.User j = rx1Var.j();
                    if (userFull != null) {
                        i3 = userFull.ttl_period;
                    } else {
                        i3 = chatFull.ttl_period;
                    }
                    undoView.k(a, i2, j, Integer.valueOf(i3), null, null);
                }
            }
        }
    }

    @Override
    public final void r() {
    }
}

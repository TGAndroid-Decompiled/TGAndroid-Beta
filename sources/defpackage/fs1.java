package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class fs1 implements r90 {
    public final rx1 a;

    public fs1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override
    public final void dismiss() {
        o8 o8Var = this.a.p9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override
    public final void o(int i, int i2) {
        int i3;
        rx1 rx1Var = this.a;
        rx1Var.getMessagesController().c5(i, rx1Var.q6);
        if (rx1Var.z8 != null || rx1Var.y8 != null) {
            rx1Var.o6();
            UndoView undoView = rx1Var.R3;
            if (undoView == null) {
                return;
            }
            long j = rx1Var.q6;
            TLRPC.User user = rx1Var.f;
            TLRPC.UserFull userFull = rx1Var.z8;
            if (userFull != null) {
                i3 = userFull.ttl_period;
            } else {
                i3 = rx1Var.y8.ttl_period;
            }
            undoView.k(j, i2, user, Integer.valueOf(i3), null, null);
        }
    }

    @Override
    public final void r() {
    }
}

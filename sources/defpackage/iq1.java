package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class iq1 implements w70 {
    public final bw1 a;

    public iq1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        bw1 bw1Var = this.a;
        bw1Var.getMessagesController().U4(i, bw1Var.l6);
        if (bw1Var.t8 != null || bw1Var.s8 != null) {
            bw1Var.i6();
            UndoView undoView = bw1Var.N3;
            if (undoView == null) {
                return;
            }
            long j = bw1Var.l6;
            TLRPC.User user = bw1Var.f;
            TLRPC.UserFull userFull = bw1Var.t8;
            if (userFull != null) {
                i3 = userFull.ttl_period;
            } else {
                i3 = bw1Var.s8.ttl_period;
            }
            undoView.k(j, i2, user, Integer.valueOf(i3), null, null);
        }
    }

    @Override
    public final void dismiss() {
        m8 m8Var = this.a.i9;
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override
    public final void Q() {
    }
}

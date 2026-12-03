package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class jq1 implements x70 {
    public final cw1 a;

    public jq1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        cw1 cw1Var = this.a;
        cw1Var.getMessagesController().W4(i, cw1Var.l6);
        if (cw1Var.t8 != null || cw1Var.s8 != null) {
            cw1Var.i6();
            UndoView undoView = cw1Var.N3;
            if (undoView == null) {
                return;
            }
            long j = cw1Var.l6;
            TLRPC.User user = cw1Var.f;
            TLRPC.UserFull userFull = cw1Var.t8;
            if (userFull != null) {
                i3 = userFull.ttl_period;
            } else {
                i3 = cw1Var.s8.ttl_period;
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

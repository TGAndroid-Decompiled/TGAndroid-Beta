package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class jp1 implements z60 {
    public final cv1 a;

    public jp1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override
    public final void H(int i, int i2) {
        int i3;
        cv1 cv1Var = this.a;
        cv1Var.getMessagesController().V4(i, cv1Var.l6);
        if (cv1Var.s8 != null || cv1Var.r8 != null) {
            cv1Var.h6();
            UndoView undoView = cv1Var.N3;
            if (undoView == null) {
                return;
            }
            long j = cv1Var.l6;
            TLRPC.User user = cv1Var.f;
            TLRPC.UserFull userFull = cv1Var.s8;
            if (userFull != null) {
                i3 = userFull.ttl_period;
            } else {
                i3 = cv1Var.r8.ttl_period;
            }
            undoView.k(j, i2, user, Integer.valueOf(i3), null, null);
        }
    }

    @Override
    public final void dismiss() {
        m8 m8Var = this.a.h9;
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override
    public final void N() {
    }
}

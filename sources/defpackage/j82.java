package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class j82 implements z60 {
    public final m8[] a;
    public final m82 b;

    public j82(m82 m82Var, m8[] m8VarArr) {
        this.b = m82Var;
        this.a = m8VarArr;
    }

    @Override
    public final void A(int i, int i2) {
        int i3;
        cv1 cv1Var = this.b.H;
        if (cv1Var != null) {
            cv1Var.getMessagesController().V4(i, cv1Var.a());
            TLRPC.ChatFull chatFull = cv1Var.s8;
            TLRPC.UserFull userFull = cv1Var.t8;
            if (userFull != null || chatFull != null) {
                cv1Var.h6();
                UndoView undoView = cv1Var.N3;
                if (undoView != null) {
                    long a = cv1Var.a();
                    TLRPC.User i4 = cv1Var.i();
                    if (userFull != null) {
                        i3 = userFull.ttl_period;
                    } else {
                        i3 = chatFull.ttl_period;
                    }
                    undoView.k(a, i2, i4, Integer.valueOf(i3), null, null);
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        m8 m8Var = this.a[0];
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override
    public final void G() {
    }
}

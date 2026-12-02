package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class q92 implements w70 {
    public final m8[] a;
    public final t92 b;

    public q92(t92 t92Var, m8[] m8VarArr) {
        this.b = t92Var;
        this.a = m8VarArr;
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        bw1 bw1Var = this.b.H;
        if (bw1Var != null) {
            bw1Var.getMessagesController().U4(i, bw1Var.a());
            TLRPC.ChatFull chatFull = bw1Var.s8;
            TLRPC.UserFull userFull = bw1Var.t8;
            if (userFull != null || chatFull != null) {
                bw1Var.i6();
                UndoView undoView = bw1Var.N3;
                if (undoView != null) {
                    long a = bw1Var.a();
                    TLRPC.User i4 = bw1Var.i();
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
    public final void Q() {
    }
}

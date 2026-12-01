package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class d92 implements j70 {
    public final m8[] a;
    public final g92 b;

    public d92(g92 g92Var, m8[] m8VarArr) {
        this.b = g92Var;
        this.a = m8VarArr;
    }

    @Override
    public final void E(int i, int i2) {
        int i3;
        ov1 ov1Var = this.b.H;
        if (ov1Var != null) {
            ov1Var.getMessagesController().V4(i, ov1Var.a());
            TLRPC.ChatFull chatFull = ov1Var.s8;
            TLRPC.UserFull userFull = ov1Var.t8;
            if (userFull != null || chatFull != null) {
                ov1Var.h6();
                UndoView undoView = ov1Var.N3;
                if (undoView != null) {
                    long a = ov1Var.a();
                    TLRPC.User i4 = ov1Var.i();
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

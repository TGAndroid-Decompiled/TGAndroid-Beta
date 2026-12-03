package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class r92 implements x70 {
    public final m8[] a;
    public final u92 b;

    public r92(u92 u92Var, m8[] m8VarArr) {
        this.b = u92Var;
        this.a = m8VarArr;
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        cw1 cw1Var = this.b.H;
        if (cw1Var != null) {
            cw1Var.getMessagesController().W4(i, cw1Var.a());
            TLRPC.ChatFull chatFull = cw1Var.s8;
            TLRPC.UserFull userFull = cw1Var.t8;
            if (userFull != null || chatFull != null) {
                cw1Var.i6();
                UndoView undoView = cw1Var.N3;
                if (undoView != null) {
                    long a = cw1Var.a();
                    TLRPC.User i4 = cw1Var.i();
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

package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class f92 implements z70 {
    public final m8[] a;
    public final i92 b;

    public f92(i92 i92Var, m8[] m8VarArr) {
        this.b = i92Var;
        this.a = m8VarArr;
    }

    @Override
    public final void D(int i, int i2) {
        int i3;
        zv1 zv1Var = this.b.H;
        if (zv1Var != null) {
            zv1Var.getMessagesController().W4(i, zv1Var.a());
            TLRPC.ChatFull chatFull = zv1Var.r8;
            TLRPC.UserFull userFull = zv1Var.s8;
            if (userFull != null || chatFull != null) {
                zv1Var.i6();
                UndoView undoView = zv1Var.N3;
                if (undoView != null) {
                    long a = zv1Var.a();
                    TLRPC.User i4 = zv1Var.i();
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

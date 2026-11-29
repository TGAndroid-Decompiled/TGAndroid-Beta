package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class hq1 implements z70 {
    public final zv1 a;

    public hq1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void D(int i, int i2) {
        int i3;
        zv1 zv1Var = this.a;
        zv1Var.getMessagesController().W4(i, zv1Var.l6);
        if (zv1Var.s8 != null || zv1Var.r8 != null) {
            zv1Var.i6();
            UndoView undoView = zv1Var.N3;
            if (undoView == null) {
                return;
            }
            long j = zv1Var.l6;
            TLRPC.User user = zv1Var.f;
            TLRPC.UserFull userFull = zv1Var.s8;
            if (userFull != null) {
                i3 = userFull.ttl_period;
            } else {
                i3 = zv1Var.r8.ttl_period;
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
    public final void G() {
    }
}

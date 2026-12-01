package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class vp1 implements j70 {
    public final ov1 a;

    public vp1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override
    public final void E(int i, int i2) {
        int i3;
        ov1 ov1Var = this.a;
        ov1Var.getMessagesController().V4(i, ov1Var.l6);
        if (ov1Var.t8 != null || ov1Var.s8 != null) {
            ov1Var.h6();
            UndoView undoView = ov1Var.N3;
            if (undoView == null) {
                return;
            }
            long j = ov1Var.l6;
            TLRPC.User user = ov1Var.f;
            TLRPC.UserFull userFull = ov1Var.t8;
            if (userFull != null) {
                i3 = userFull.ttl_period;
            } else {
                i3 = ov1Var.s8.ttl_period;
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
    public final void G() {
    }
}

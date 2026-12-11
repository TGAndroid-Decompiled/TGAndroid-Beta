package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class rq1 implements h80 {
    public final hw1 a;

    public rq1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override
    public final void dismiss() {
        o8 o8Var = this.a.i9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override
    public final void p(int i, int i2) {
        int i3;
        hw1 hw1Var = this.a;
        hw1Var.getMessagesController().W4(i, hw1Var.l6);
        if (hw1Var.t8 != null || hw1Var.s8 != null) {
            hw1Var.j6();
            UndoView undoView = hw1Var.N3;
            if (undoView == null) {
                return;
            }
            long j = hw1Var.l6;
            TLRPC.User user = hw1Var.f;
            TLRPC.UserFull userFull = hw1Var.t8;
            if (userFull != null) {
                i3 = userFull.ttl_period;
            } else {
                i3 = hw1Var.s8.ttl_period;
            }
            undoView.k(j, i2, user, Integer.valueOf(i3), null, null);
        }
    }

    @Override
    public final void v() {
    }
}

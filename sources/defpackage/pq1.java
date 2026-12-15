package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class pq1 implements i80 {
    public final gw1 a;

    public pq1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override
    public final void dismiss() {
        o8 o8Var = this.a.i9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override
    public final void v(int i, int i2) {
        int i3;
        gw1 gw1Var = this.a;
        gw1Var.getMessagesController().W4(i, gw1Var.l6);
        if (gw1Var.t8 != null || gw1Var.s8 != null) {
            gw1Var.h6();
            UndoView undoView = gw1Var.N3;
            if (undoView == null) {
                return;
            }
            long j = gw1Var.l6;
            TLRPC.User user = gw1Var.f;
            TLRPC.UserFull userFull = gw1Var.t8;
            if (userFull != null) {
                i3 = userFull.ttl_period;
            } else {
                i3 = gw1Var.s8.ttl_period;
            }
            undoView.k(j, i2, user, Integer.valueOf(i3), null, null);
        }
    }

    @Override
    public final void w() {
    }
}

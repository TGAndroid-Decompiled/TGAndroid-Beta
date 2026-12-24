package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class nq1 implements i80 {
    public final zv1 a;

    public nq1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void dismiss() {
        o8 o8Var = this.a.k9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override
    public final void j(int i, int i2) {
        int i3;
        zv1 zv1Var = this.a;
        zv1Var.getMessagesController().Y4(i, zv1Var.m6);
        if (zv1Var.v8 != null || zv1Var.u8 != null) {
            zv1Var.h6();
            UndoView undoView = zv1Var.O3;
            if (undoView == null) {
                return;
            }
            long j = zv1Var.m6;
            TLRPC.User user = zv1Var.f;
            TLRPC.UserFull userFull = zv1Var.v8;
            if (userFull != null) {
                i3 = userFull.ttl_period;
            } else {
                i3 = zv1Var.u8.ttl_period;
            }
            undoView.k(j, i2, user, Integer.valueOf(i3), null, null);
        }
    }

    @Override
    public final void I() {
    }
}

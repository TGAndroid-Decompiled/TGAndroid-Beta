package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class mr1 implements t80 {
    public final zw1 a;

    public mr1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override
    public final void dismiss() {
        o8 o8Var = this.a.m9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override
    public final void e(int i, int i2) {
        int i3;
        zw1 zw1Var = this.a;
        zw1Var.getMessagesController().W4(i, zw1Var.o6);
        if (zw1Var.w8 != null || zw1Var.v8 != null) {
            zw1Var.o6();
            UndoView undoView = zw1Var.Q3;
            if (undoView == null) {
                return;
            }
            long j = zw1Var.o6;
            TLRPC.User user = zw1Var.f;
            TLRPC.UserFull userFull = zw1Var.w8;
            if (userFull != null) {
                i3 = userFull.ttl_period;
            } else {
                i3 = zw1Var.v8.ttl_period;
            }
            undoView.k(j, i2, user, Integer.valueOf(i3), null, null);
        }
    }

    @Override
    public final void j() {
    }
}

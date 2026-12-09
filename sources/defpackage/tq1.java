package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class tq1 implements h80 {
    public final kw1 a;

    public tq1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override
    public final void dismiss() {
        o8 o8Var = this.a.i9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override
    public final void l(int i, int i2) {
        int i3;
        kw1 kw1Var = this.a;
        kw1Var.getMessagesController().W4(i, kw1Var.l6);
        if (kw1Var.t8 != null || kw1Var.s8 != null) {
            kw1Var.i6();
            UndoView undoView = kw1Var.N3;
            if (undoView == null) {
                return;
            }
            long j = kw1Var.l6;
            TLRPC.User user = kw1Var.f;
            TLRPC.UserFull userFull = kw1Var.t8;
            if (userFull != null) {
                i3 = userFull.ttl_period;
            } else {
                i3 = kw1Var.s8.ttl_period;
            }
            undoView.k(j, i2, user, Integer.valueOf(i3), null, null);
        }
    }

    @Override
    public final void B() {
    }
}

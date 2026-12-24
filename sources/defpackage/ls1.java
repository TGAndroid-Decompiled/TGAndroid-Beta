package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class ls1 implements t90 {
    public final yx1 a;

    public ls1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    @Override
    public final void dismiss() {
        o8 o8Var = this.a.o9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override
    public final void f(int i, int i2) {
        int i3;
        yx1 yx1Var = this.a;
        yx1Var.getMessagesController().a5(i, yx1Var.p6);
        if (yx1Var.y8 != null || yx1Var.x8 != null) {
            yx1Var.o6();
            UndoView undoView = yx1Var.R3;
            if (undoView == null) {
                return;
            }
            long j = yx1Var.p6;
            TLRPC.User user = yx1Var.f;
            TLRPC.UserFull userFull = yx1Var.y8;
            if (userFull != null) {
                i3 = userFull.ttl_period;
            } else {
                i3 = yx1Var.x8.ttl_period;
            }
            undoView.k(j, i2, user, Integer.valueOf(i3), null, null);
        }
    }

    @Override
    public final void l() {
    }
}

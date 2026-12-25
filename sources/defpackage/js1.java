package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class js1 implements t90 {
    public final wx1 a;

    public js1(wx1 wx1Var) {
        this.a = wx1Var;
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
        wx1 wx1Var = this.a;
        wx1Var.getMessagesController().b5(i, wx1Var.p6);
        if (wx1Var.y8 != null || wx1Var.x8 != null) {
            wx1Var.o6();
            UndoView undoView = wx1Var.R3;
            if (undoView == null) {
                return;
            }
            long j = wx1Var.p6;
            TLRPC.User user = wx1Var.f;
            TLRPC.UserFull userFull = wx1Var.y8;
            if (userFull != null) {
                i3 = userFull.ttl_period;
            } else {
                i3 = wx1Var.x8.ttl_period;
            }
            undoView.k(j, i2, user, Integer.valueOf(i3), null, null);
        }
    }

    @Override
    public final void l() {
    }
}

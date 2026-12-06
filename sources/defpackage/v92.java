package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class v92 implements c80 {
    public final o8[] a;
    public final y92 b;

    public v92(y92 y92Var, o8[] o8VarArr) {
        this.b = y92Var;
        this.a = o8VarArr;
    }

    @Override
    public final void dismiss() {
        o8 o8Var = this.a[0];
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override
    public final void p(int i, int i2) {
        int i3;
        gw1 gw1Var = this.b.H;
        if (gw1Var != null) {
            gw1Var.getMessagesController().W4(i, gw1Var.a());
            TLRPC.ChatFull chatFull = gw1Var.s8;
            TLRPC.UserFull userFull = gw1Var.t8;
            if (userFull != null || chatFull != null) {
                gw1Var.i6();
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    long a = gw1Var.a();
                    TLRPC.User i4 = gw1Var.i();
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
    public final void x() {
    }
}

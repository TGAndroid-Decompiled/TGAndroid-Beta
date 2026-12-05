package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class q92 implements x70 {
    public final n8[] a;
    public final t92 b;

    public q92(t92 t92Var, n8[] n8VarArr) {
        this.b = t92Var;
        this.a = n8VarArr;
    }

    @Override
    public final void dismiss() {
        n8 n8Var = this.a[0];
        if (n8Var != null) {
            n8Var.dismiss();
        }
    }

    @Override
    public final void x(int i, int i2) {
        int i3;
        bw1 bw1Var = this.b.H;
        if (bw1Var != null) {
            bw1Var.getMessagesController().W4(i, bw1Var.a());
            TLRPC.ChatFull chatFull = bw1Var.s8;
            TLRPC.UserFull userFull = bw1Var.t8;
            if (userFull != null || chatFull != null) {
                bw1Var.i6();
                UndoView undoView = bw1Var.N3;
                if (undoView != null) {
                    long a = bw1Var.a();
                    TLRPC.User h = bw1Var.h();
                    if (userFull != null) {
                        i3 = userFull.ttl_period;
                    } else {
                        i3 = chatFull.ttl_period;
                    }
                    undoView.k(a, i2, h, Integer.valueOf(i3), null, null);
                }
            }
        }
    }

    @Override
    public final void L() {
    }
}

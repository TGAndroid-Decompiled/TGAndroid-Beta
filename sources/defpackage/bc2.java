package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class bc2 implements t90 {
    public final o8[] a;
    public final ec2 b;

    public bc2(ec2 ec2Var, o8[] o8VarArr) {
        this.b = ec2Var;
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
    public final void f(int i, int i2) {
        int i3;
        yx1 yx1Var = this.b.K;
        if (yx1Var != null) {
            yx1Var.getMessagesController().a5(i, yx1Var.a());
            TLRPC.ChatFull chatFull = yx1Var.x8;
            TLRPC.UserFull userFull = yx1Var.y8;
            if (userFull != null || chatFull != null) {
                yx1Var.o6();
                UndoView undoView = yx1Var.R3;
                if (undoView != null) {
                    long a = yx1Var.a();
                    TLRPC.User j = yx1Var.j();
                    if (userFull != null) {
                        i3 = userFull.ttl_period;
                    } else {
                        i3 = chatFull.ttl_period;
                    }
                    undoView.k(a, i2, j, Integer.valueOf(i3), null, null);
                }
            }
        }
    }

    @Override
    public final void l() {
    }
}

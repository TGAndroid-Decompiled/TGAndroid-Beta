package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class ab2 implements t80 {
    public final o8[] a;
    public final db2 b;

    public ab2(db2 db2Var, o8[] o8VarArr) {
        this.b = db2Var;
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
    public final void e(int i, int i2) {
        int i3;
        zw1 zw1Var = this.b.K;
        if (zw1Var != null) {
            zw1Var.getMessagesController().W4(i, zw1Var.a());
            TLRPC.ChatFull chatFull = zw1Var.v8;
            TLRPC.UserFull userFull = zw1Var.w8;
            if (userFull != null || chatFull != null) {
                zw1Var.o6();
                UndoView undoView = zw1Var.Q3;
                if (undoView != null) {
                    long a = zw1Var.a();
                    TLRPC.User j = zw1Var.j();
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
    public final void j() {
    }
}

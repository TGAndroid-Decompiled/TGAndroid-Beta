package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class fz9 extends rma {
    public final kz9 T2;

    public fz9(kz9 kz9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.T2 = kz9Var;
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = xo6Var.m();
        UndoView undoView = this.T2.M;
        if (m == 1) {
            undoView.m(((yxb) xo6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(xo6Var.m()), null, null);
        }
    }
}

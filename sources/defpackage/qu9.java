package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class qu9 extends dia {
    public final vu9 U2;

    public qu9(vu9 vu9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.U2 = vu9Var;
    }

    @Override
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = ik6Var.m();
        UndoView undoView = this.U2.J;
        if (m == 1) {
            undoView.m(((TLRPC.Dialog) ik6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(ik6Var.m()), null, null);
        }
    }
}

package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class cy9 extends qla {
    public final hy9 Q2;

    public cy9(hy9 hy9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.Q2 = hy9Var;
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = qm6Var.m();
        UndoView undoView = this.Q2.J;
        if (m == 1) {
            undoView.m(((TLRPC.Dialog) qm6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(qm6Var.m()), null, null);
        }
    }
}

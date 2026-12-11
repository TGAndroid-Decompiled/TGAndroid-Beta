package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class py9 extends gma {
    public final uy9 Q2;

    public py9(uy9 uy9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.Q2 = uy9Var;
    }

    @Override
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = vn6Var.m();
        UndoView undoView = this.Q2.J;
        if (m == 1) {
            undoView.m(((TLRPC.Dialog) vn6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(vn6Var.m()), null, null);
        }
    }
}

package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class rt9 extends dha {
    public final wt9 U2;

    public rt9(wt9 wt9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.U2 = wt9Var;
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = zj6Var.m();
        UndoView undoView = this.U2.J;
        if (m == 1) {
            undoView.m(((TLRPC.Dialog) zj6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(zj6Var.m()), null, null);
        }
    }
}

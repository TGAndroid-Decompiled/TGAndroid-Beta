package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class jw9 extends zja {
    public final ow9 Q2;

    public jw9(ow9 ow9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.Q2 = ow9Var;
    }

    @Override
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = bm6Var.m();
        UndoView undoView = this.Q2.J;
        if (m == 1) {
            undoView.m(((TLRPC.Dialog) bm6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(bm6Var.m()), null, null);
        }
    }
}

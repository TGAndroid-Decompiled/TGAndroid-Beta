package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class rx9 extends fla {
    public final wx9 Q2;

    public rx9(wx9 wx9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.Q2 = wx9Var;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = lm6Var.m();
        UndoView undoView = this.Q2.J;
        if (m == 1) {
            undoView.m(((TLRPC.Dialog) lm6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(lm6Var.m()), null, null);
        }
    }
}

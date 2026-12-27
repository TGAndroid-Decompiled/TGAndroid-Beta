package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class t8a extends bxa {
    public final y8a T2;

    public t8a(y8a y8aVar, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.T2 = y8aVar;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = fv6Var.m();
        UndoView undoView = this.T2.M;
        if (m == 1) {
            undoView.m(((TLRPC.Dialog) fv6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(fv6Var.m()), null, null);
        }
    }
}

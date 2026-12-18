package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class m7a extends tva {
    public final r7a T2;

    public m7a(r7a r7aVar, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.T2 = r7aVar;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = cu6Var.m();
        UndoView undoView = this.T2.M;
        if (m == 1) {
            undoView.m(((TLRPC.Dialog) cu6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(cu6Var.m()), null, null);
        }
    }
}

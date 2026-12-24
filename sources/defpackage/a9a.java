package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class a9a extends jxa {
    public final f9a T2;

    public a9a(f9a f9aVar, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.T2 = f9aVar;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = mv6Var.m();
        UndoView undoView = this.T2.M;
        if (m == 1) {
            undoView.m(((TLRPC.Dialog) mv6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(mv6Var.m()), null, null);
        }
    }
}

package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class a8a extends jwa {
    public final f8a T2;

    public a8a(f8a f8aVar, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.T2 = f8aVar;
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = jv6Var.m();
        UndoView undoView = this.T2.M;
        if (m == 1) {
            undoView.m(((TLRPC.Dialog) jv6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(jv6Var.m()), null, null);
        }
    }
}

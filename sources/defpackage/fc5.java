package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class fc5 extends zja {
    public final fd5 Q2;

    public fc5(fd5 fd5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = fd5Var;
    }

    @Override
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = bm6Var.m();
        fd5 fd5Var = this.Q2;
        if (m == 1) {
            fd5Var.X0().m(((TLRPC.Dialog) bm6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            fd5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(bm6Var.m()), null, null);
        }
    }
}

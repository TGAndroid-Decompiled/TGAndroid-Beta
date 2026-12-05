package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class nc5 extends fla {
    public final nd5 Q2;

    public nc5(nd5 nd5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = nd5Var;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = lm6Var.m();
        nd5 nd5Var = this.Q2;
        if (m == 1) {
            nd5Var.X0().m(((TLRPC.Dialog) lm6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            nd5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(lm6Var.m()), null, null);
        }
    }
}

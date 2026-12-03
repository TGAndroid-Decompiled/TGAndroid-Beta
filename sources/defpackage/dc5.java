package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class dc5 extends yja {
    public final dd5 Q2;

    public dc5(dd5 dd5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = dd5Var;
    }

    @Override
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = zl6Var.m();
        dd5 dd5Var = this.Q2;
        if (m == 1) {
            dd5Var.X0().m(((TLRPC.Dialog) zl6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            dd5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(zl6Var.m()), null, null);
        }
    }
}

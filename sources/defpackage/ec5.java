package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ec5 extends zja {
    public final ed5 Q2;

    public ec5(ed5 ed5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = ed5Var;
    }

    @Override
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = am6Var.m();
        ed5 ed5Var = this.Q2;
        if (m == 1) {
            ed5Var.X0().m(((TLRPC.Dialog) am6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            ed5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(am6Var.m()), null, null);
        }
    }
}

package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class tc5 extends qla {
    public final td5 Q2;

    public tc5(td5 td5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = td5Var;
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = qm6Var.m();
        td5 td5Var = this.Q2;
        if (m == 1) {
            td5Var.X0().m(((TLRPC.Dialog) qm6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            td5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(qm6Var.m()), null, null);
        }
    }
}

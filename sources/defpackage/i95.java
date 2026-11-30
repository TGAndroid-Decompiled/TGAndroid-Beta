package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class i95 extends xga {
    public final ha5 U2;

    public i95(ha5 ha5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.U2 = ha5Var;
    }

    @Override
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = ej6Var.m();
        ha5 ha5Var = this.U2;
        if (m == 1) {
            ha5Var.d1().m(((TLRPC.Dialog) ej6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            ha5Var.d1().k(0L, 41, Integer.valueOf(i), Integer.valueOf(ej6Var.m()), null, null);
        }
    }
}

package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class rj5 extends tva {
    public final rk5 T2;

    public rj5(rk5 rk5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = rk5Var;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = cu6Var.m();
        rk5 rk5Var = this.T2;
        if (m == 1) {
            rk5Var.X0().m(((TLRPC.Dialog) cu6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            rk5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(cu6Var.m()), null, null);
        }
    }
}

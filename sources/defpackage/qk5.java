package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class qk5 extends bxa {
    public final pl5 T2;

    public qk5(pl5 pl5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = pl5Var;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = fv6Var.m();
        pl5 pl5Var = this.T2;
        if (m == 1) {
            pl5Var.Y0().m(((TLRPC.Dialog) fv6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            pl5Var.Y0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(fv6Var.m()), null, null);
        }
    }
}

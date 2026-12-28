package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class qf5 extends rma {
    public final mg5 T2;

    public qf5(mg5 mg5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = mg5Var;
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = xo6Var.m();
        mg5 mg5Var = this.T2;
        if (m == 1) {
            mg5Var.Y0().m(((yxb) xo6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            mg5Var.Y0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(xo6Var.m()), null, null);
        }
    }
}

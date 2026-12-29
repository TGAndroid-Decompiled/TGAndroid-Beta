package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class sf5 extends noa {
    public final og5 T2;

    public sf5(og5 og5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = og5Var;
    }

    @Override
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = sp6Var.m();
        og5 og5Var = this.T2;
        if (m == 1) {
            og5Var.Y0().m(((g0c) sp6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            og5Var.Y0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(sp6Var.m()), null, null);
        }
    }
}

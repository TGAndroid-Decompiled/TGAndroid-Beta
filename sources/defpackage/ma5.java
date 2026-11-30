package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ma5 extends dia {
    public final lb5 U2;

    public ma5(lb5 lb5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.U2 = lb5Var;
    }

    @Override
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = ik6Var.m();
        lb5 lb5Var = this.U2;
        if (m == 1) {
            lb5Var.d1().m(((TLRPC.Dialog) ik6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            lb5Var.d1().k(0L, 41, Integer.valueOf(i), Integer.valueOf(ik6Var.m()), null, null);
        }
    }
}

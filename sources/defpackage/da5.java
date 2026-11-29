package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class da5 extends dha {
    public final db5 U2;

    public da5(db5 db5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.U2 = db5Var;
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = zj6Var.m();
        db5 db5Var = this.U2;
        if (m == 1) {
            db5Var.d1().m(((TLRPC.Dialog) zj6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            db5Var.d1().k(0L, 41, Integer.valueOf(i), Integer.valueOf(zj6Var.m()), null, null);
        }
    }
}

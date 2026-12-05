package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class pxb extends fla {
    public final rxb Q2;

    public pxb(rxb rxbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = rxbVar;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = lm6Var.m();
        cyb cybVar = this.Q2.a;
        if (m == 1) {
            cybVar.n0.m(((TLRPC.Dialog) lm6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            cybVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(lm6Var.m()), null, null);
        }
    }
}

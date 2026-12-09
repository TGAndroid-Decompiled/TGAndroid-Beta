package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class qyb extends nma {
    public final syb Q2;

    public qyb(syb sybVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = sybVar;
    }

    @Override
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = wn6Var.m();
        dzb dzbVar = this.Q2.a;
        if (m == 1) {
            dzbVar.n0.m(((TLRPC.Dialog) wn6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            dzbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(wn6Var.m()), null, null);
        }
    }
}

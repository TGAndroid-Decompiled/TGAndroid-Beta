package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class fvb extends ija {
    public final hvb Q2;

    public fvb(hvb hvbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = hvbVar;
    }

    @Override
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = gl6Var.m();
        svb svbVar = this.Q2.a;
        if (m == 1) {
            svbVar.n0.m(((TLRPC.Dialog) gl6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            svbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(gl6Var.m()), null, null);
        }
    }
}

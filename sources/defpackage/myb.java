package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class myb extends gma {
    public final oyb Q2;

    public myb(oyb oybVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = oybVar;
    }

    @Override
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = vn6Var.m();
        zyb zybVar = this.Q2.a;
        if (m == 1) {
            zybVar.n0.m(((TLRPC.Dialog) vn6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            zybVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(vn6Var.m()), null, null);
        }
    }
}

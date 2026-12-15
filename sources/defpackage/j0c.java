package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class j0c extends tna {
    public final l0c Q2;

    public j0c(l0c l0cVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = l0cVar;
    }

    @Override
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = to6Var.m();
        w0c w0cVar = this.Q2.a;
        if (m == 1) {
            w0cVar.n0.m(((TLRPC.Dialog) to6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            w0cVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(to6Var.m()), null, null);
        }
    }
}

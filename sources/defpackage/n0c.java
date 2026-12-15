package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class n0c extends wna {
    public final p0c Q2;

    public n0c(p0c p0cVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = p0cVar;
    }

    @Override
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = wo6Var.m();
        a1c a1cVar = this.Q2.a;
        if (m == 1) {
            a1cVar.n0.m(((TLRPC.Dialog) wo6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            a1cVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(wo6Var.m()), null, null);
        }
    }
}

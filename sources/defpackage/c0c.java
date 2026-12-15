package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class c0c extends qna {
    public final e0c Q2;

    public c0c(e0c e0cVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = e0cVar;
    }

    @Override
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = ro6Var.m();
        p0c p0cVar = this.Q2.a;
        if (m == 1) {
            p0cVar.n0.m(((TLRPC.Dialog) ro6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            p0cVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(ro6Var.m()), null, null);
        }
    }
}

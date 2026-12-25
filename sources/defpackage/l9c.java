package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class l9c extends jwa {
    public final n9c T2;

    public l9c(n9c n9cVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = n9cVar;
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = jv6Var.m();
        y9c y9cVar = this.T2.a;
        if (m == 1) {
            y9cVar.q0.m(((TLRPC.Dialog) jv6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            y9cVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(jv6Var.m()), null, null);
        }
    }
}

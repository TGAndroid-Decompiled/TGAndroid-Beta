package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class ele extends rma {
    public final uv8 T2;

    public ele(uv8 uv8Var, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = uv8Var;
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = xo6Var.m();
        ple pleVar = (ple) this.T2.b;
        if (m == 1) {
            pleVar.q0.m(((yxb) xo6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            pleVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(xo6Var.m()), null, null);
        }
    }
}

package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class doe extends noa {
    public final sv8 T2;

    public doe(sv8 sv8Var, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = sv8Var;
    }

    @Override
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = sp6Var.m();
        ooe ooeVar = (ooe) this.T2.b;
        if (m == 1) {
            ooeVar.q0.m(((g0c) sp6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            ooeVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(sp6Var.m()), null, null);
        }
    }
}

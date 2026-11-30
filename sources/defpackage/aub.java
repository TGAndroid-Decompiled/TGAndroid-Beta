package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class aub extends dia {
    public final cub U2;

    public aub(cub cubVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.U2 = cubVar;
    }

    @Override
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = ik6Var.m();
        nub nubVar = this.U2.a;
        if (m == 1) {
            nubVar.n0.m(((TLRPC.Dialog) ik6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            nubVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(ik6Var.m()), null, null);
        }
    }
}

package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class awb extends zja {
    public final cwb Q2;

    public awb(cwb cwbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = cwbVar;
    }

    @Override
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = am6Var.m();
        nwb nwbVar = this.Q2.a;
        if (m == 1) {
            nwbVar.n0.m(((TLRPC.Dialog) am6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            nwbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(am6Var.m()), null, null);
        }
    }
}

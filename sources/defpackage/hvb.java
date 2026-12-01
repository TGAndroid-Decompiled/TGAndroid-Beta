package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class hvb extends jja {
    public final jvb Q2;

    public hvb(jvb jvbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = jvbVar;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = fl6Var.m();
        uvb uvbVar = this.Q2.a;
        if (m == 1) {
            uvbVar.n0.m(((TLRPC.Dialog) fl6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            uvbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(fl6Var.m()), null, null);
        }
    }
}

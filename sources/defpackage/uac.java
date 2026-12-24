package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class uac extends jxa {
    public final wac T2;

    public uac(wac wacVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = wacVar;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = mv6Var.m();
        hbc hbcVar = this.T2.a;
        if (m == 1) {
            hbcVar.q0.m(((TLRPC.Dialog) mv6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            hbcVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(mv6Var.m()), null, null);
        }
    }
}

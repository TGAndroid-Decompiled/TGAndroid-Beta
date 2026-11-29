package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class ftb extends dha {
    public final htb U2;

    public ftb(htb htbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.U2 = htbVar;
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = zj6Var.m();
        stb stbVar = this.U2.a;
        if (m == 1) {
            stbVar.n0.m(((TLRPC.Dialog) zj6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            stbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(zj6Var.m()), null, null);
        }
    }
}

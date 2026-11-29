package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class c76 extends dha {
    public final g76 U2;

    public c76(g76 g76Var, Context context, String str, String str2, wqb wqbVar) {
        super(context, null, str, false, str2, false, wqbVar);
        this.U2 = g76Var;
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (zj6Var != null && zj6Var.m() == 1) {
            long j = ((TLRPC.Dialog) zj6Var.n(0)).id;
            if (j != 0 && j != aec.h(this.a).e()) {
                a0 = nd6.a0(null, null, 2131748906, ye7.t1(this.a).B1(j, true));
            } else {
                a0 = nd6.M0(2131748907, null);
            }
        } else {
            a0 = nd6.a0(null, null, 2131748909, nd6.G(i, "Chats", new Object[0]));
        }
        this.U2.e(hm.S2(a0));
    }
}

package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class rq6 extends tna {
    public final sq6 Q2;

    public rq6(sq6 sq6Var, Context context, String str, String str2, yxb yxbVar) {
        super(context, null, str, false, str2, false, yxbVar);
        this.Q2 = sq6Var;
    }

    @Override
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        vq6 vq6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (to6Var != null && to6Var.m() == 1) {
            long j = ((TLRPC.Dialog) to6Var.n(0)).id;
            if (j != 0 && j != vq6Var.getUserConfig().e()) {
                a0 = hi6.a0(null, null, 2131748905, vq6Var.getMessagesController().A1(j, true));
            } else {
                a0 = hi6.M0(2131748906, null);
            }
        } else {
            a0 = hi6.a0(null, null, 2131748908, hi6.G(i, "Chats", new Object[0]));
        }
        e41 Q = m41.b0(vq6Var).Q(2131624029, 36, bm.V2(a0));
        Q.s = false;
        Q.k(true);
    }
}

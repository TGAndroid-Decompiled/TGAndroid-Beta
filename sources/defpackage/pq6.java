package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class pq6 extends qna {
    public final qq6 Q2;

    public pq6(qq6 qq6Var, Context context, String str, String str2, rxb rxbVar) {
        super(context, null, str, false, str2, false, rxbVar);
        this.Q2 = qq6Var;
    }

    @Override
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        tq6 tq6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (ro6Var != null && ro6Var.m() == 1) {
            long j = ((TLRPC.Dialog) ro6Var.n(0)).id;
            if (j != 0 && j != tq6Var.getUserConfig().e()) {
                a0 = fi6.a0(null, null, 2131748905, tq6Var.getMessagesController().A1(j, true));
            } else {
                a0 = fi6.M0(2131748906, null);
            }
        } else {
            a0 = fi6.a0(null, null, 2131748908, fi6.G(i, "Chats", new Object[0]));
        }
        e41 Q = m41.b0(tq6Var).Q(2131624029, 36, bm.V2(a0));
        Q.s = false;
        Q.k(true);
    }
}

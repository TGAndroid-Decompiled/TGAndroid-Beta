package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class jo6 extends fla {
    public final ko6 Q2;

    public jo6(ko6 ko6Var, Context context, String str, String str2, hvb hvbVar) {
        super(context, null, str, false, str2, false, hvbVar);
        this.Q2 = ko6Var;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        no6 no6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (lm6Var != null && lm6Var.m() == 1) {
            long j = ((TLRPC.Dialog) lm6Var.n(0)).id;
            if (j != 0 && j != no6Var.getUserConfig().e()) {
                a0 = ag6.a0(null, null, 2131748930, no6Var.getMessagesController().A1(j, true));
            } else {
                a0 = ag6.M0(2131748931, null);
            }
        } else {
            a0 = ag6.a0(null, null, 2131748933, ag6.G(i, "Chats", new Object[0]));
        }
        u31 Q = c41.b0(no6Var).Q(2131624029, 36, pl.U2(a0));
        Q.s = false;
        Q.k(true);
    }
}

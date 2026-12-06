package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class po6 extends qla {
    public final qo6 Q2;

    public po6(qo6 qo6Var, Context context, String str, String str2, nvb nvbVar) {
        super(context, null, str, false, str2, false, nvbVar);
        this.Q2 = qo6Var;
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        to6 to6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (qm6Var != null && qm6Var.m() == 1) {
            long j = ((TLRPC.Dialog) qm6Var.n(0)).id;
            if (j != 0 && j != to6Var.getUserConfig().e()) {
                a0 = fg6.a0(null, null, 2131748931, to6Var.getMessagesController().A1(j, true));
            } else {
                a0 = fg6.M0(2131748932, null);
            }
        } else {
            a0 = fg6.a0(null, null, 2131748934, fg6.G(i, "Chats", new Object[0]));
        }
        z31 Q = h41.b0(to6Var).Q(2131624029, 36, ul.U2(a0));
        Q.s = false;
        Q.k(true);
    }
}

package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class kr6 extends tpa {
    public final lr6 Q2;

    public kr6(lr6 lr6Var, Context context, String str, String str2, k0c k0cVar) {
        super(context, null, str, false, str2, false, k0cVar);
        this.Q2 = lr6Var;
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        or6 or6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (kp6Var != null && kp6Var.m() == 1) {
            long j = ((TLRPC.Dialog) kp6Var.n(0)).id;
            if (j != 0 && j != or6Var.getUserConfig().e()) {
                a0 = wi6.a0(null, null, 2131748856, or6Var.getMessagesController().C1(j, true));
            } else {
                a0 = wi6.M0(2131748857, null);
            }
        } else {
            a0 = wi6.a0(null, null, 2131748859, wi6.G(i, "Chats", new Object[0]));
        }
        b41 Q = j41.b0(or6Var).Q(2131624029, 36, bm.W2(a0));
        Q.s = false;
        Q.k(true);
    }
}

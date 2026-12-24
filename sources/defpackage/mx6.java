package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class mx6 extends jxa {
    public final nx6 T2;

    public mx6(nx6 nx6Var, Context context, String str, String str2, h8c h8cVar) {
        super(context, null, str, false, str2, false, h8cVar);
        this.T2 = nx6Var;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        qx6 qx6Var = this.T2.O;
        if (!z) {
            return;
        }
        if (mv6Var != null && mv6Var.m() == 1) {
            long j = ((TLRPC.Dialog) mv6Var.n(0)).id;
            if (j != 0 && j != qx6Var.getUserConfig().e()) {
                a0 = xo6.a0(null, null, 2131748823, qx6Var.getMessagesController().D1(j, true));
            } else {
                a0 = xo6.M0(2131748824, null);
            }
        } else {
            a0 = xo6.a0(null, null, 2131748826, xo6.G(i, "Chats", new Object[0]));
        }
        w51 Q = d61.b0(qx6Var).Q(2131624029, 36, cn.W2(a0));
        Q.s = false;
        Q.k(true);
    }
}

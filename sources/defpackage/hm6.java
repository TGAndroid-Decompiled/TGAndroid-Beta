package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class hm6 extends dia {
    public final im6 U2;

    public hm6(im6 im6Var, Context context, String str, String str2, trb trbVar) {
        super(context, null, str, false, str2, false, trbVar);
        this.U2 = im6Var;
    }

    @Override
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        lm6 lm6Var = this.U2.L;
        if (!z) {
            return;
        }
        if (ik6Var != null && ik6Var.m() == 1) {
            long j = ((TLRPC.Dialog) ik6Var.n(0)).id;
            if (j != 0 && j != lm6Var.getUserConfig().e()) {
                a0 = xd6.a0(null, null, 2131748930, lm6Var.getMessagesController().A1(j, true));
            } else {
                a0 = xd6.M0(2131748931, null);
            }
        } else {
            a0 = xd6.a0(null, null, 2131748933, xd6.G(i, "Chats", new Object[0]));
        }
        w21 Q = e31.b0(lm6Var).Q(2131624029, 36, hl.T2(a0));
        Q.s = false;
        Q.k(true);
    }
}

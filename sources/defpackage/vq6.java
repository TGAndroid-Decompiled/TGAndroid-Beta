package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class vq6 extends rma {
    public final wq6 T2;

    public vq6(wq6 wq6Var, Context context, String str, String str2, wie wieVar) {
        super(context, null, str, false, str2, false, wieVar);
        this.T2 = wq6Var;
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        xq6 xq6Var = this.T2.O;
        if (!z) {
            return;
        }
        if (xo6Var != null && xo6Var.m() == 1) {
            long j = ((yxb) xo6Var.n(0)).id;
            if (j != 0 && j != xq6Var.getUserConfig().e()) {
                a0 = ki6.a0(null, null, 2131748826, xq6Var.getMessagesController().E1(j, true));
            } else {
                a0 = ki6.M0(2131748827, null);
            }
        } else {
            a0 = ki6.a0(null, null, 2131748829, ki6.G(i, "Chats", new Object[0]));
        }
        n41 Q = u41.b0(xq6Var).Q(2131624029, 36, nm.X2(a0));
        Q.s = false;
        Q.k(true);
    }
}

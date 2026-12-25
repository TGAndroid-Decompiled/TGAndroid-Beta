package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class jx6 extends jwa {
    public final kx6 T2;

    public jx6(kx6 kx6Var, Context context, String str, String str2, z6c z6cVar) {
        super(context, null, str, false, str2, false, z6cVar);
        this.T2 = kx6Var;
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        nx6 nx6Var = this.T2.O;
        if (!z) {
            return;
        }
        if (jv6Var != null && jv6Var.m() == 1) {
            long j = ((TLRPC.Dialog) jv6Var.n(0)).id;
            if (j != 0 && j != nx6Var.getUserConfig().e()) {
                a0 = uo6.a0(null, null, 2131748826, nx6Var.getMessagesController().E1(j, true));
            } else {
                a0 = uo6.M0(2131748827, null);
            }
        } else {
            a0 = uo6.a0(null, null, 2131748829, uo6.G(i, "Chats", new Object[0]));
        }
        u51 Q = b61.b0(nx6Var).Q(2131624029, 36, cn.W2(a0));
        Q.s = false;
        Q.k(true);
    }
}

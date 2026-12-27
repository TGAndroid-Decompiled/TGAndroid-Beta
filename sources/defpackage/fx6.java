package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class fx6 extends bxa {
    public final gx6 T2;

    public fx6(gx6 gx6Var, Context context, String str, String str2, krd krdVar) {
        super(context, null, str, false, str2, false, krdVar);
        this.T2 = gx6Var;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        jx6 jx6Var = this.T2.O;
        if (!z) {
            return;
        }
        if (fv6Var != null && fv6Var.m() == 1) {
            long j = ((TLRPC.Dialog) fv6Var.n(0)).id;
            if (j != 0 && j != jx6Var.getUserConfig().e()) {
                a0 = qo6.a0(null, null, 2131748826, jx6Var.getMessagesController().E1(j, true));
            } else {
                a0 = qo6.M0(2131748827, null);
            }
        } else {
            a0 = qo6.a0(null, null, 2131748829, qo6.G(i, "Chats", new Object[0]));
        }
        q51 Q = x51.b0(jx6Var).Q(2131624029, 36, an.X2(a0));
        Q.s = false;
        Q.k(true);
    }
}

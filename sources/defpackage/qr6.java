package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class qr6 extends noa {
    public final rr6 T2;

    public qr6(rr6 rr6Var, Context context, String str, String str2, ule uleVar) {
        super(context, null, str, false, str2, false, uleVar);
        this.T2 = rr6Var;
    }

    @Override
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        sr6 sr6Var = this.T2.O;
        if (!z) {
            return;
        }
        if (sp6Var != null && sp6Var.m() == 1) {
            long j = ((g0c) sp6Var.n(0)).id;
            if (j != 0 && j != sr6Var.getUserConfig().e()) {
                a0 = fj6.a0(null, null, 2131748826, sr6Var.getMessagesController().E1(j, true));
            } else {
                a0 = fj6.M0(2131748827, null);
            }
        } else {
            a0 = fj6.a0(null, null, 2131748829, fj6.G(i, "Chats", new Object[0]));
        }
        o41 Q = v41.b0(sr6Var).Q(2131624029, 36, nm.X2(a0));
        Q.s = false;
        Q.k(true);
    }
}

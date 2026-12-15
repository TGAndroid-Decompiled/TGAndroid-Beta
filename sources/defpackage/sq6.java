package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class sq6 extends una {
    public final tq6 Q2;

    public sq6(tq6 tq6Var, Context context, String str, String str2, ayb aybVar) {
        super(context, null, str, false, str2, false, aybVar);
        this.Q2 = tq6Var;
    }

    @Override
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        wq6 wq6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (uo6Var != null && uo6Var.m() == 1) {
            long j = ((TLRPC.Dialog) uo6Var.n(0)).id;
            if (j != 0 && j != wq6Var.getUserConfig().e()) {
                a0 = ii6.a0(null, null, 2131748905, wq6Var.getMessagesController().A1(j, true));
            } else {
                a0 = ii6.M0(2131748906, null);
            }
        } else {
            a0 = ii6.a0(null, null, 2131748908, ii6.G(i, "Chats", new Object[0]));
        }
        e41 Q = m41.b0(wq6Var).Q(2131624029, 36, bm.V2(a0));
        Q.s = false;
        Q.k(true);
    }
}

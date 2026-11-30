package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class dl6 extends xga {
    public final el6 U2;

    public dl6(el6 el6Var, Context context, String str, String str2, kqb kqbVar) {
        super(context, null, str, false, str2, false, kqbVar);
        this.U2 = el6Var;
    }

    @Override
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        hl6 hl6Var = this.U2.L;
        if (!z) {
            return;
        }
        if (ej6Var != null && ej6Var.m() == 1) {
            long j = ((TLRPC.Dialog) ej6Var.n(0)).id;
            if (j != 0 && j != hl6Var.getUserConfig().e()) {
                a0 = sc6.a0(null, null, 2131748930, hl6Var.getMessagesController().A1(j, true));
            } else {
                a0 = sc6.M0(2131748931, null);
            }
        } else {
            a0 = sc6.a0(null, null, 2131748933, sc6.G(i, "Chats", new Object[0]));
        }
        w21 Q = e31.b0(hl6Var).Q(2131624029, 36, gl.T2(a0));
        Q.s = false;
        Q.k(true);
    }
}

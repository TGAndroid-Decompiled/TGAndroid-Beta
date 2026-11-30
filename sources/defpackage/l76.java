package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class l76 extends dia {
    public final p76 U2;

    public l76(p76 p76Var, Context context, String str, String str2, trb trbVar) {
        super(context, null, str, false, str2, false, trbVar);
        this.U2 = p76Var;
    }

    @Override
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (ik6Var != null && ik6Var.m() == 1) {
            long j = ((TLRPC.Dialog) ik6Var.n(0)).id;
            if (j != 0 && j != wec.h(this.a).e()) {
                a0 = xd6.a0(null, null, 2131748930, ef7.s1(this.a).A1(j, true));
            } else {
                a0 = xd6.M0(2131748931, null);
            }
        } else {
            a0 = xd6.a0(null, null, 2131748933, xd6.G(i, "Chats", new Object[0]));
        }
        this.U2.e(hl.T2(a0));
    }
}

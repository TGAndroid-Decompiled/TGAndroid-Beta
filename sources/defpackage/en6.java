package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class en6 extends fja {
    public final fn6 Q2;

    public en6(fn6 fn6Var, Context context, String str, String str2, vsb vsbVar) {
        super(context, null, str, false, str2, false, vsbVar);
        this.Q2 = fn6Var;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        in6 in6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (fl6Var != null && fl6Var.m() == 1) {
            long j = ((TLRPC.Dialog) fl6Var.n(0)).id;
            if (j != 0 && j != in6Var.getUserConfig().e()) {
                a0 = ue6.a0(null, null, 2131748930, in6Var.getMessagesController().A1(j, true));
            } else {
                a0 = ue6.M0(2131748931, null);
            }
        } else {
            a0 = ue6.a0(null, null, 2131748933, ue6.G(i, "Chats", new Object[0]));
        }
        h31 Q = p31.b0(in6Var).Q(2131624029, 36, gl.T2(a0));
        Q.s = false;
        Q.k(true);
    }
}

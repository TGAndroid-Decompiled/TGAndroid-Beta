package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class fn6 extends ija {
    public final gn6 Q2;

    public fn6(gn6 gn6Var, Context context, String str, String str2, ysb ysbVar) {
        super(context, null, str, false, str2, false, ysbVar);
        this.Q2 = gn6Var;
    }

    @Override
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        jn6 jn6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (gl6Var != null && gl6Var.m() == 1) {
            long j = ((TLRPC.Dialog) gl6Var.n(0)).id;
            if (j != 0 && j != jn6Var.getUserConfig().e()) {
                a0 = ve6.a0(null, null, 2131748930, jn6Var.getMessagesController().A1(j, true));
            } else {
                a0 = ve6.M0(2131748931, null);
            }
        } else {
            a0 = ve6.a0(null, null, 2131748933, ve6.G(i, "Chats", new Object[0]));
        }
        h31 Q = p31.b0(jn6Var).Q(2131624029, 36, gl.T2(a0));
        Q.s = false;
        Q.k(true);
    }
}

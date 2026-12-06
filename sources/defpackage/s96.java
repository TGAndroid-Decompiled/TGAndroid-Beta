package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class s96 extends qla {
    public final w96 Q2;

    public s96(w96 w96Var, Context context, String str, String str2, nvb nvbVar) {
        super(context, null, str, false, str2, false, nvbVar);
        this.Q2 = w96Var;
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (qm6Var != null && qm6Var.m() == 1) {
            long j = ((TLRPC.Dialog) qm6Var.n(0)).id;
            if (j != 0 && j != uic.h(this.a).e()) {
                a0 = fg6.a0(null, null, 2131748931, qh7.s1(this.a).A1(j, true));
            } else {
                a0 = fg6.M0(2131748932, null);
            }
        } else {
            a0 = fg6.a0(null, null, 2131748934, fg6.G(i, "Chats", new Object[0]));
        }
        this.Q2.e(ul.U2(a0));
    }
}

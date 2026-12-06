package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ha1 extends qla {
    public final qy0 Q2;

    public ha1(Context context, String str, String str2, nvb nvbVar, qy0 qy0Var) {
        super(context, null, str, false, str2, false, nvbVar);
        this.Q2 = qy0Var;
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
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
            if (qm6Var == null) {
                m = 1;
            } else {
                m = qm6Var.m();
            }
            a0 = fg6.a0(null, null, 2131748934, fg6.G(m, "Chats", new Object[0]));
        }
        z31 Q = new h41(this.Q2.E, this.H0).Q(2131624029, 36, ul.U2(a0));
        Q.s = false;
        Q.j();
    }
}

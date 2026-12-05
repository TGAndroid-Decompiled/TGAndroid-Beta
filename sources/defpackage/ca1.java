package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ca1 extends fla {
    public final ly0 Q2;

    public ca1(Context context, String str, String str2, hvb hvbVar, ly0 ly0Var) {
        super(context, null, str, false, str2, false, hvbVar);
        this.Q2 = ly0Var;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (lm6Var != null && lm6Var.m() == 1) {
            long j = ((TLRPC.Dialog) lm6Var.n(0)).id;
            if (j != 0 && j != nic.h(this.a).e()) {
                a0 = ag6.a0(null, null, 2131748930, kh7.s1(this.a).A1(j, true));
            } else {
                a0 = ag6.M0(2131748931, null);
            }
        } else {
            if (lm6Var == null) {
                m = 1;
            } else {
                m = lm6Var.m();
            }
            a0 = ag6.a0(null, null, 2131748933, ag6.G(m, "Chats", new Object[0]));
        }
        u31 Q = new c41(this.Q2.E, this.H0).Q(2131624029, 36, pl.U2(a0));
        Q.s = false;
        Q.j();
    }
}

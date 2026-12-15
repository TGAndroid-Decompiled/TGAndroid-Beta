package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class pa1 extends wna {
    public final vy0 Q2;

    public pa1(Context context, String str, String str2, cyb cybVar, vy0 vy0Var) {
        super(context, null, str, false, str2, false, cybVar);
        this.Q2 = vy0Var;
    }

    @Override
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (wo6Var != null && wo6Var.m() == 1) {
            long j = ((TLRPC.Dialog) wo6Var.n(0)).id;
            if (j != 0 && j != ilc.h(this.a).e()) {
                a0 = ki6.a0(null, null, 2131748905, oj7.s1(this.a).A1(j, true));
            } else {
                a0 = ki6.M0(2131748906, null);
            }
        } else {
            if (wo6Var == null) {
                m = 1;
            } else {
                m = wo6Var.m();
            }
            a0 = ki6.a0(null, null, 2131748908, ki6.G(m, "Chats", new Object[0]));
        }
        e41 Q = new m41(this.Q2.E, this.H0).Q(2131624029, 36, bm.V2(a0));
        Q.s = false;
        Q.j();
    }
}
